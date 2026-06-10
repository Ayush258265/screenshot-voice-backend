package com.voiceannotated.screenshot.service;

import com.voiceannotated.screenshot.entity.Screenshot;
import com.voiceannotated.screenshot.entity.User;
import com.voiceannotated.screenshot.entity.VoiceNote;
import com.voiceannotated.screenshot.exception.ResourceNotFoundException;
import com.voiceannotated.screenshot.repository.VoiceNoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Service
public class VoiceService {

	@Autowired
	private VoiceNoteRepository voiceNoteRepository;

	@Autowired
	private ScreenshotService screenshotService;

	@Autowired
	private UserService userService;

	@Autowired
	private StorageService storageService;

	// Add voice to existing screenshot (replaces if exists)
	@Transactional
	public void attachVoiceToScreenshot(Long userId, Long screenshotId, MultipartFile voiceFile, Boolean isUserVoice) {
		User user = userService.getUserById(userId);
		Screenshot screenshot = screenshotService.getScreenshotByIdAndUser(screenshotId, userId);

		// Check if voice already exists - DELETE IT FIRST
		Optional<VoiceNote> existingVoice = voiceNoteRepository.findByScreenshot(screenshot);
		if (existingVoice.isPresent()) {
			VoiceNote voiceToDelete = existingVoice.get();
			// Delete file from storage
			storageService.deleteFile(userId, "voice", voiceToDelete.getFilename());
			// Delete from database
			voiceNoteRepository.delete(voiceToDelete);
		}

		// Save new voice file
		String voiceFilename = storageService.saveVoiceFile(userId, voiceFile);
		String voicePath = storageService.getFilePath(userId, "voice", voiceFilename);

		// Create voice note record
		VoiceNote voiceNote = new VoiceNote(screenshot, user, voiceFilename, voicePath);
		if (isUserVoice != null) {
			voiceNote.setUserVoice(isUserVoice);
		}
		voiceNote.setDuration(0);

		voiceNoteRepository.save(voiceNote);

		// Update screenshot
		screenshot.setHasVoice(true);
		screenshotService.save(screenshot);
	}

	// Get voice resource for playback
	public Resource getVoiceResource(Long userId, Long screenshotId) {
		VoiceNote voiceNote = screenshotService.getVoiceNoteForScreenshot(userId, screenshotId);
		return storageService.loadFileAsResource(userId, "voice", voiceNote.getFilename());
	}

	// Delete voice note only (keep screenshot)
	@Transactional
	public void deleteVoiceNote(Long userId, Long screenshotId) {
		VoiceNote voiceNote = screenshotService.getVoiceNoteForScreenshot(userId, screenshotId);

		// Delete file
		storageService.deleteFile(userId, "voice", voiceNote.getFilename());

		// Delete database record
		voiceNoteRepository.delete(voiceNote);

		// Update screenshot hasVoice flag
		Screenshot screenshot = screenshotService.getScreenshotByIdAndUser(screenshotId, userId);
		screenshot.setHasVoice(false);
		screenshotService.save(screenshot);
	}
}