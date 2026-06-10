package com.voiceannotated.screenshot.controller;

import com.voiceannotated.screenshot.dto.ApiResponseDTO;
import com.voiceannotated.screenshot.entity.VoiceNote;
import com.voiceannotated.screenshot.service.ScreenshotService;
import com.voiceannotated.screenshot.service.VoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/voice")
@CrossOrigin(origins = "*")
public class VoiceController {

	@Autowired
	private VoiceService voiceService;

	@Autowired
	private ScreenshotService screenshotService; // Add this

	// Add voice to existing screenshot
	@PostMapping("/{screenshotId}/user/{userId}")
	public ResponseEntity<ApiResponseDTO<Void>> addVoiceToScreenshot(@PathVariable Long screenshotId,
			@PathVariable Long userId, @RequestParam("voice") MultipartFile voiceFile,
			@RequestParam(value = "isUserVoice", required = false) Boolean isUserVoice) {

		voiceService.attachVoiceToScreenshot(userId, screenshotId, voiceFile, isUserVoice);
		return ResponseEntity.ok(ApiResponseDTO.success("Voice note added successfully", null));
	}

	// Play voice note
	// Play voice note
	@GetMapping("/{screenshotId}/play/user/{userId}")
	public ResponseEntity<Resource> playVoice(@PathVariable Long screenshotId, @PathVariable Long userId) {

		try {
			Resource voiceResource = voiceService.getVoiceResource(userId, screenshotId);

			// Get the file extension to determine content type
			String filename = voiceResource.getFilename();
			String contentType = "audio/wav"; // default

			if (filename.endsWith(".mp3")) {
				contentType = "audio/mpeg";
			} else if (filename.endsWith(".wav")) {
				contentType = "audio/wav";
			} else if (filename.endsWith(".m4a")) {
				contentType = "audio/mp4";
			}

			return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
					.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
					.body(voiceResource);
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).build();
		}
	}

	// Delete voice note (keep screenshot)
	@DeleteMapping("/{screenshotId}/user/{userId}")
	public ResponseEntity<ApiResponseDTO<Void>> deleteVoiceNote(@PathVariable Long screenshotId,
			@PathVariable Long userId) {
		voiceService.deleteVoiceNote(userId, screenshotId);
		return ResponseEntity.ok(ApiResponseDTO.success("Voice note deleted successfully", null));
	}

	// Debug endpoint - test if voice exists
	@GetMapping("/test/{screenshotId}/user/{userId}")
	public ResponseEntity<String> testVoice(@PathVariable Long screenshotId, @PathVariable Long userId) {
		try {
			VoiceNote voiceNote = screenshotService.getVoiceNoteForScreenshot(userId, screenshotId);
			return ResponseEntity.ok("Voice found: " + voiceNote.getFilename() + " at " + voiceNote.getFilePath());
		} catch (Exception e) {
			return ResponseEntity.status(500).body("Error: " + e.getMessage());
		}
	}
}