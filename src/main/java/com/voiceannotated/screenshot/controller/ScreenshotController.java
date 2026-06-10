package com.voiceannotated.screenshot.controller;

import com.voiceannotated.screenshot.dto.ApiResponseDTO;
import com.voiceannotated.screenshot.dto.RenameScreenshotDTO;
import com.voiceannotated.screenshot.dto.ScreenshotResponseDTO;
import com.voiceannotated.screenshot.dto.ScreenshotUploadDTO;
import com.voiceannotated.screenshot.entity.Screenshot;
import com.voiceannotated.screenshot.service.ScreenshotService;
import com.voiceannotated.screenshot.service.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/screenshots")
@CrossOrigin(origins = "*")
public class ScreenshotController {

	@Autowired
	private ScreenshotService screenshotService;

	@Autowired
	private StorageService storageService;

	// Upload screenshot (with optional voice)
	@PostMapping("/upload/{userId}")
	public ResponseEntity<ApiResponseDTO<ScreenshotResponseDTO>> uploadScreenshot(@PathVariable Long userId,
			@RequestParam("screenshot") MultipartFile screenshotFile,
			@RequestParam(value = "voice", required = false) MultipartFile voiceFile,
			@RequestParam(value = "renamedName", required = false) String renamedName,
			@RequestParam(value = "isUserVoice", required = false) Boolean isUserVoice) {

		ScreenshotUploadDTO uploadDTO = new ScreenshotUploadDTO();
		uploadDTO.setScreenshot(screenshotFile);
		uploadDTO.setVoice(voiceFile);
		uploadDTO.setRenamedName(renamedName);
		uploadDTO.setIsUserVoice(isUserVoice != null ? isUserVoice : true);

		ScreenshotResponseDTO result = screenshotService.uploadScreenshot(userId, uploadDTO);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponseDTO.success("Screenshot uploaded successfully", result));
	}

	// Get all screenshots for a user
	@GetMapping("/user/{userId}")
	public ResponseEntity<ApiResponseDTO<List<ScreenshotResponseDTO>>> getUserScreenshots(@PathVariable Long userId) {
		List<ScreenshotResponseDTO> screenshots = screenshotService.getUserScreenshots(userId);
		return ResponseEntity.ok(ApiResponseDTO.success(screenshots));
	}

	// Get single screenshot by ID (metadata only - no file)
	@GetMapping("/{screenshotId}/user/{userId}")
	public ResponseEntity<ApiResponseDTO<ScreenshotResponseDTO>> getScreenshot(@PathVariable Long screenshotId,
			@PathVariable Long userId) {
		ScreenshotResponseDTO screenshot = screenshotService.getScreenshotDTOByIdAndUser(screenshotId, userId);
		return ResponseEntity.ok(ApiResponseDTO.success(screenshot));
	}

	// Get screenshot image file (ONLY ONE VERSION - KEEP THIS)
	@GetMapping("/{screenshotId}/user/{userId}/file")
	public ResponseEntity<Resource> getScreenshotFile(@PathVariable Long screenshotId, @PathVariable Long userId) {

		Screenshot screenshot = screenshotService.getScreenshotByIdAndUser(screenshotId, userId);
		Resource resource = storageService.loadFileAsResource(userId, "screenshot", screenshot.getFilename());

		return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).header("Cache-Control", "max-age=3600")
				.body(resource);
	}

	// Rename screenshot
	@PutMapping("/rename")
	public ResponseEntity<ApiResponseDTO<ScreenshotResponseDTO>> renameScreenshot(
			@RequestBody RenameScreenshotDTO renameDTO) {
		ScreenshotResponseDTO result = screenshotService.renameScreenshot(renameDTO.getUserId(), renameDTO);
		return ResponseEntity.ok(ApiResponseDTO.success("Renamed successfully", result));
	}

	// Delete screenshot
	@DeleteMapping("/{screenshotId}/user/{userId}")
	public ResponseEntity<ApiResponseDTO<Void>> deleteScreenshot(@PathVariable Long screenshotId,
			@PathVariable Long userId) {
		screenshotService.deleteScreenshot(userId, screenshotId);
		return ResponseEntity.ok(ApiResponseDTO.success("Screenshot deleted successfully", null));
	}
}