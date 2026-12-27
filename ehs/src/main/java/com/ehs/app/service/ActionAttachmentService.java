package com.ehs.app.service;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Optional;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ehs.app.constants.EhsConstants;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.model.WorkPermitAction;
import com.ehs.app.repository.WorkActionRepository;

/**
 * The file attached next to a comment (Approve / Reject, Re-Submit, Close), at most 10 MB.
 *
 * The screen first saves the step as before (that code is unchanged), then sends the file here.
 * It is kept with the newest step of that permit done by that employee: the row they just
 * approved, rejected, re-submitted or closed (pending and skipped rows are left out). Saved under
 * UPLOAD_PATH_COSTING_QUOTATION/{permit}/actions/{row}/ and opened again by the row id only, so
 * no server path ever goes to the browser.
 */
@Service
public class ActionAttachmentService {

	public static final long MAX_BYTES = 10L * 1024 * 1024;

	/** Same list as the screen (src/lib/attachments.js), taken from TMS. */
	public static final java.util.List<String> ALLOWED_EXT = Arrays.asList(
			"png", "jpg", "jpeg", "pdf", "doc", "docx", "xls", "xlsx", "csv");

	@Autowired
	WorkActionRepository workActionRepository;

	public void attach(long workId, long empCode, MultipartFile file) throws ApplicationException, Exception {
		if (file == null || file.isEmpty()) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, "Please choose a file to attach.");
		}
		String ext = FilenameUtils.getExtension(file.getOriginalFilename() == null ? "" : file.getOriginalFilename()).toLowerCase();
		if (!ALLOWED_EXT.contains(ext)) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, "This file type cannot be attached. Allowed types: "
					+ String.join(", ", ALLOWED_EXT) + ".");
		}
		if (file.getSize() > MAX_BYTES) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, "The attachment is larger than 10 MB. Please attach a smaller file.");
		}
		Optional<WorkPermitAction> step = workActionRepository.findFirstByEhsIdAndEhsActionAuthoIdAndEhsActionNotInOrderByIdDesc(
				workId, empCode, Arrays.asList(0, EhsConstants.ACTION_SKIPPED));
		if (!step.isPresent()) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, "No step of this work permit was found for you to attach the file to.");
		}
		WorkPermitAction row = step.get();

		// Same cleaning of the name as the permit attachment: letters and digits only, extension kept.
		String original = file.getOriginalFilename() == null ? "attachment" : file.getOriginalFilename();
		String extension = FilenameUtils.getExtension(original).replaceAll("[^a-zA-Z0-9]", "");
		String baseName = FilenameUtils.getBaseName(original).replaceAll("[^a-zA-Z0-9]", " ").trim();
		String fileName = (baseName.isEmpty() ? "attachment" : baseName) + (extension.isEmpty() ? "" : "." + extension);

		Path folder = Paths.get(EhsConstants.IFileConstants.UPLOAD_PATH_COSTING_QUOTATION, String.valueOf(workId),
				"actions", String.valueOf(row.getId()));
		Files.createDirectories(folder);
		// One file per step: a new one replaces the old.
		if (row.getEhsAttachment() != null) {
			Files.deleteIfExists(Paths.get(row.getEhsAttachment()));
		}
		Path target = folder.resolve(fileName);
		try (InputStream in = file.getInputStream()) {
			Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
		}
		row.setEhsAttachment(target.toString());
		workActionRepository.save(row);
	}

	/** The stored file of a history row, or an error the screen can show. */
	public Path fileOf(long actionId) throws ApplicationException {
		Optional<WorkPermitAction> row = workActionRepository.findById(actionId);
		if (!row.isPresent() || row.get().getEhsAttachment() == null) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, "No attachment found.");
		}
		Path path = Paths.get(row.get().getEhsAttachment());
		if (!Files.isReadable(path)) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, "The attached file is no longer on the server.");
		}
		return path;
	}
}
