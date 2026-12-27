package com.ehs.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ehs.app.model.NewLoginAccess;

public interface NewLoginAccessRepository extends JpaRepository<NewLoginAccess, Long> {

	/** An employee's row(s) with this status (1 = active). */
	List<NewLoginAccess> findByEmpCodeAndStatus(Long empCode, int status);

	/** Every row with this status: used to check one plant head / safety officer per plant. */
	List<NewLoginAccess> findByStatus(int status);

	/** The employee's other row that is not deleted (pass status -1 and the edited row's id, or -1). */
	Optional<NewLoginAccess> findFirstByEmpCodeAndStatusNotAndIdNot(Long empCode, int status, Long id);

	/**
	 * All of the employee's rows that are not deleted, other than the edited one (pass status -1 and
	 * the edited row's id, or -1). An employee may have several rows: one per role, because the
	 * role can differ from plant to plant.
	 */
	List<NewLoginAccess> findByEmpCodeAndStatusNotAndIdNot(Long empCode, int status, Long id);

	/** The active holder of a role on a plant: plant_code and role_id are comma lists. */
	@Query(value = "select * from new_ehs_login_access where status = 1 "
			+ "and find_in_set(:plantCode, plant_code) > 0 and find_in_set(:roleId, role_id) > 0 "
			+ "order by id limit 1", nativeQuery = true)
	Optional<NewLoginAccess> findActiveHolder(@Param("plantCode") String plantCode, @Param("roleId") String roleId);
}
