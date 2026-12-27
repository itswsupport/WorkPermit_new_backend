package com.ehs.app.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ehs.app.constants.EhsConstants;
import com.ehs.app.constants.EhsConstants.IAccessStatus;
import com.ehs.app.constants.EhsConstants.INewRoleConstants;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.Plant;
import com.ehs.app.login.repository.PlantRepository;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.model.NewLoginAccess;
import com.ehs.app.model.WorkPermitAction;
import com.ehs.app.repository.NewLoginAccessRepository;
import com.ehs.app.repository.WorkActionRepository;

/**
 * Who approves a work permit for a plant, from new_ehs_login_access.
 *
 * DYNAMIC APPROVAL FLOW (2026-12-27, same rules as the VAS project's LoginAccessApprovers):
 *
 *   Employee → Approver-1 (role 4, ehs_level_of 1) → Approver-2 (role 5, ehs_level_of 2)
 *
 *   A level with no active approver for the permit's plant is SKIPPED (an "Approver-X Skipped"
 *   row is written to the history), e.g.
 *       Approver-1 not set  →  Approver-2 only (final)
 *       Approver-2 not set  →  Approver-1 only (final)
 *       neither set         →  the request cannot be sent
 *   The requester is never their own approver: their own level is skipped.
 *   The LAST level that has an approver gives the final approval. The next level is looked up
 *   at the moment of each approval, so an approver added (or removed) while a request is in
 *   progress is used from the next step on.
 *
 * A permit stores db_ems.plant_mst.plant_id; the access table stores plant codes (a comma list
 * per employee), so the plant is matched by its code.
 */
@Service
public class PlantApproverService {

	public static final int LEVEL_1 = 1;
	public static final int LEVEL_2 = 2;

	/** The levels, in order, with the role whose holder approves at each. */
	private static final int[] LEVELS = { LEVEL_1, LEVEL_2 };

	@Autowired
	PlantRepository plantRepository;

	@Autowired
	NewLoginAccessRepository newLoginAccessRepository;

	@Autowired
	WorkActionRepository workActionRepository;

	/** A level passed over, and why (shown in the Approval History). */
	public static class Skip {
		public final int level;
		public final String reason;

		Skip(int level, String reason) {
			this.level = level;
			this.reason = reason;
		}
	}

	/**
	 * Where a request goes after a level: the levels skipped on the way, then the next level and
	 * its approver — or no next level (level null) when every later level was skipped.
	 */
	public static class Route {
		public final List<Skip> skipped;
		public final Integer level;
		public final Integer approver;

		Route(List<Skip> skipped, Integer level, Integer approver) {
			this.skipped = Collections.unmodifiableList(skipped);
			this.level = level;
			this.approver = approver;
		}

		public boolean hasNext() {
			return level != null;
		}
	}

	/** "Approver-1" / "Approver-2", as people read it. */
	public static String label(int level) {
		return "Approver-" + level;
	}

	/**
	 * The next level AFTER {@code afterLevel} (0 = from the start: raise / re-submit) that has an
	 * approver for the plant, with the levels skipped before it. Nothing is written here.
	 */
	public Route route(long plantId, long requesterCode, int afterLevel) {
		List<Skip> skipped = new ArrayList<>();
		for (int level : LEVELS) {
			if (level <= afterLevel) {
				continue;
			}
			Integer holder = findHolder(plantId, roleOf(level));
			if (holder != null && holder.longValue() != requesterCode) {
				return new Route(skipped, level, holder);
			}
			skipped.add(new Skip(level, holder == null
					? "Skipped: no active " + label(level) + " in Login Access for plant " + plantText(plantId) + "."
					: "Skipped: the " + label(level) + " of plant " + plantText(plantId)
							+ " is the employee who raised this request."));
		}
		return new Route(skipped, null, null);
	}

	/**
	 * Writes the route into ehs_action_grid: one "Skipped" row (ehs_action 5) per level passed
	 * over, then — when there is a next level — the pending row (ehs_action 0) for its approver.
	 * Skipped rows carry the requester as ehs_action_autho (a real employee, so every join works);
	 * the screen shows them as "Approver-X" with the reason in the comment.
	 */
	public void writeRoute(long workId, long requesterCode, Route route, String date, String time) {
		for (Skip skip : route.skipped) {
			WorkPermitAction row = new WorkPermitAction();
			row.setEhsId(workId);
			row.setEmpCode(requesterCode);
			row.setEhsActionAuthoId(requesterCode);
			row.setEhsLevelOf(skip.level);
			row.setEhsAction(EhsConstants.ACTION_SKIPPED);
			row.setEhsComment(skip.reason);
			row.setEhsActionDate(date);
			row.setEhsActionTime(time);
			workActionRepository.save(row);
		}
		if (route.hasNext()) {
			WorkPermitAction pending = new WorkPermitAction();
			pending.setEhsId(workId);
			pending.setEmpCode(requesterCode);
			pending.setEhsActionAuthoId(route.approver);
			pending.setEhsLevelOf(route.level);
			pending.setEhsAction(0);
			pending.setEhsActionDate(date);
			pending.setEhsActionTime(time);
			workActionRepository.save(pending);
		}
	}

	/** Refuses a raise / re-submit when no level has an approver. Nothing is saved before this. */
	public Route requireRoute(long plantId, long requesterCode) throws ApplicationException {
		Route route = route(plantId, requesterCode, 0);
		if (!route.hasNext()) {
			throw new ApplicationException(IResponseCode.NO_APPROVER_SET, noApproverMessage(plantId));
		}
		return route;
	}

	/**
	 * The warning for the permit form when a plant is picked: one message when neither approver
	 * is assigned (the request could not be sent), otherwise empty — a missing level is skipped.
	 */
	public List<String> missingApprovers(long plantId) {
		List<String> missing = new ArrayList<>();
		if (findPlantHead(plantId) == null && findSafetyOfficer(plantId) == null) {
			missing.add(noApproverMessage(plantId));
		}
		return missing;
	}

	public String noApproverMessage(long plantId) {
		return "No approver (Approver-1 or Approver-2) is assigned for plant " + plantText(plantId)
				+ ". Please raise a ticket for the same.";
	}

	/** Plant codes the employee may raise work permits for: active rows that give the USER role (6). */
	public Set<Long> userPlantCodes(long empCode) {
		Set<Long> codes = new TreeSet<>();
		for (NewLoginAccess access : newLoginAccessRepository.findByEmpCodeAndStatus(empCode, IAccessStatus.ACTIVE)) {
			if (access.roleIdList().contains(INewRoleConstants.USER_ROLE)) {
				codes.addAll(access.plantCodeList());
			}
		}
		return codes;
	}

	/** Refuses a raise / re-submit for a plant where the requester has no USER role. */
	public void requireUserPlant(long plantId, long requesterCode) throws ApplicationException {
		Set<Long> allowed = userPlantCodes(requesterCode);
		Long plantCode = plantCodeOf(plantId);
		if (plantCode != null && allowed.contains(plantCode)) {
			return;
		}
		String message = allowed.isEmpty()
				? "You do not have the USER role in Login Access, so you cannot raise a work permit.\nPlease raise a ticket to get access."
				: "You cannot raise a work permit for plant " + plantText(plantId) + ".\nYou can raise work permits only for plant(s) "
						+ allowed.stream().map(String::valueOf).collect(Collectors.joining(", "))
						+ ". Please raise a ticket if you need this plant.";
		throw new ApplicationException(IResponseCode.PLANT_NOT_ALLOWED, message);
	}

	/** Approver-1 (role 4, PLANT HEAD) of the plant, or null. */
	public Integer findPlantHead(long plantId) {
		return findHolder(plantId, INewRoleConstants.PLANT_HEAD);
	}

	/** Approver-2 (role 5, SAFETY OFFICER) of the plant, or null. */
	public Integer findSafetyOfficer(long plantId) {
		return findHolder(plantId, INewRoleConstants.SAFETY_OFFICER);
	}

	private static long roleOf(int level) {
		return level == LEVEL_1 ? INewRoleConstants.PLANT_HEAD : INewRoleConstants.SAFETY_OFFICER;
	}

	/** "1001 (PLANT NAME)". */
	private String plantText(long plantId) {
		Optional<Plant> plant = plantRepository.findById(plantId);
		return plant.map(p -> {
			String code = p.getPlantCode() == null ? String.valueOf(plantId) : p.getPlantCode().trim();
			return p.getPlantName() == null ? code : code + " (" + p.getPlantName().trim() + ")";
		}).orElse(String.valueOf(plantId));
	}

	private Integer findHolder(long plantId, long roleId) {
		Long plantCode = plantCodeOf(plantId);
		if (plantCode == null) {
			return null;
		}
		Optional<NewLoginAccess> access = newLoginAccessRepository.findActiveHolder(String.valueOf(plantCode), String.valueOf(roleId));
		return access.map(a -> a.getEmpCode().intValue()).orElse(null);
	}

	private Long plantCodeOf(long plantId) {
		Optional<Plant> plant = plantRepository.findById(plantId);
		if (!plant.isPresent() || plant.get().getPlantCode() == null) {
			return null;
		}
		try {
			return Long.parseLong(plant.get().getPlantCode().trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}
}
