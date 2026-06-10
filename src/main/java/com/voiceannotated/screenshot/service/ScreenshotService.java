package com.voiceannotated.screenshot.service;

import com.voiceannotated.screenshot.dto.RenameScreenshotDTO;
import com.voiceannotated.screenshot.dto.ScreenshotResponseDTO;
import com.voiceannotated.screenshot.dto.ScreenshotUploadDTO;
import com.voiceannotated.screenshot.entity.Screenshot;
import com.voiceannotated.screenshot.entity.User;
import com.voiceannotated.screenshot.entity.VoiceNote;
import com.voiceannotated.screenshot.exception.FileStorageException;
import com.voiceannotated.screenshot.exception.ResourceNotFoundException;
import com.voiceannotated.screenshot.repository.ScreenshotRepository;
import com.voiceannotated.screenshot.repository.VoiceNoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ScreenshotService {

	@Autowired
	private ScreenshotRepository screenshotRepository;

	@Autowired
	private VoiceNoteRepository voiceNoteRepository;

	@Autowired
	private UserService userService;

	@Autowired
	private StorageService storageService;

	// Upload screenshot (with optional voice)
	@Transactional
	public ScreenshotResponseDTO uploadScreenshot(Long userId, ScreenshotUploadDTO uploadDTO) {
		User user = userService.getUserById(userId);
		MultipartFile screenshotFile = uploadDTO.getScreenshot();

		if (screenshotFile == null || screenshotFile.isEmpty()) {
			throw new FileStorageException("Screenshot file is required");
		}

		// Save screenshot file
		String originalFilename = screenshotFile.getOriginalFilename();
		String savedFilename = storageService.saveScreenshot(userId, screenshotFile, originalFilename);
		String filePath = storageService.getFilePath(userId, "screenshot", savedFilename);

		// Create screenshot record
		Screenshot screenshot = new Screenshot(user, savedFilename, filePath);
		screenshot.setOriginalName(originalFilename);
		screenshot.setSize(screenshotFile.getSize());

		// Set user-friendly name if provided
		if (uploadDTO.getRenamedName() != null && !uploadDTO.getRenamedName().isEmpty()) {
			screenshot.setRenamedName(uploadDTO.getRenamedName());
		}

		Screenshot savedScreenshot = screenshotRepository.save(screenshot);

		// Handle voice note if provided
		if (uploadDTO.getVoice() != null && !uploadDTO.getVoice().isEmpty()) {
			attachVoiceToScreenshot(userId, savedScreenshot.getId(), uploadDTO.getVoice(), uploadDTO.getIsUserVoice());
			savedScreenshot.setHasVoice(true);
			savedScreenshot = screenshotRepository.save(savedScreenshot);
		}

		return convertToDTO(savedScreenshot);
	}

	// Attach voice to existing screenshot (replaces if exists)
	@Transactional
	public void attachVoiceToScreenshot(Long userId, Long screenshotId, MultipartFile voiceFile, Boolean isUserVoice) {
		User user = userService.getUserById(userId);
		Screenshot screenshot = getScreenshotByIdAndUser(screenshotId, userId);

		// Check if voice already exists - DELETE IT FIRST
		Optional<VoiceNote> existingVoice = voiceNoteRepository.findByScreenshot(screenshot);
		if (existingVoice.isPresent()) {
			VoiceNote voiceToDelete = existingVoice.get();
			storageService.deleteFile(userId, "voice", voiceToDelete.getFilename());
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
		screenshotRepository.save(screenshot);
	}

	// Get all screenshots for user
	public List<ScreenshotResponseDTO> getUserScreenshots(Long userId) {
		User user = userService.getUserById(userId);
		List<Screenshot> screenshots = screenshotRepository.findByUserOrderByCreatedAtDesc(user);
		return screenshots.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Get single screenshot by ID (returns entity)
	public Screenshot getScreenshotByIdAndUser(Long screenshotId, Long userId) {
		User user = userService.getUserById(userId);
		return screenshotRepository.findByIdAndUser(screenshotId, user)
				.orElseThrow(() -> new ResourceNotFoundException("Screenshot", screenshotId));
	}

	// Get single screenshot by ID (returns DTO)
	public ScreenshotResponseDTO getScreenshotDTOByIdAndUser(Long screenshotId, Long userId) {
		Screenshot screenshot = getScreenshotByIdAndUser(screenshotId, userId);
		return convertToDTO(screenshot);
	}

	// Rename screenshot
	@Transactional
	public ScreenshotResponseDTO renameScreenshot(Long userId, RenameScreenshotDTO renameDTO) {
		Screenshot screenshot = getScreenshotByIdAndUser(renameDTO.getScreenshotId(), userId);

		if (renameDTO.getNewName() != null && !renameDTO.getNewName().isEmpty()) {
			screenshot.setRenamedName(renameDTO.getNewName());
		}

		Screenshot updated = screenshotRepository.save(screenshot);
		return convertToDTO(updated);
	}

	// Delete screenshot (and associated voice)
	@Transactional
	public void deleteScreenshot(Long userId, Long screenshotId) {
		Screenshot screenshot = getScreenshotByIdAndUser(screenshotId, userId);

		// Delete voice note if exists
		if (screenshot.isHasVoice()) {
			Optional<VoiceNote> voiceNote = voiceNoteRepository.findByScreenshot(screenshot);
			if (voiceNote.isPresent()) {
				storageService.deleteFile(userId, "voice", voiceNote.get().getFilename());
				voiceNoteRepository.delete(voiceNote.get());
			}
		}

		// Delete screenshot file
		storageService.deleteFile(userId, "screenshot", screenshot.getFilename());

		// Delete database record
		screenshotRepository.delete(screenshot);
	}

	// Get voice note for screenshot
	public VoiceNote getVoiceNoteForScreenshot(Long userId, Long screenshotId) {
		Screenshot screenshot = getScreenshotByIdAndUser(screenshotId, userId);
		return voiceNoteRepository.findByScreenshot(screenshot).orElseThrow(
				() -> new ResourceNotFoundException("Voice note not found for screenshot: " + screenshotId));
	}

	// Save screenshot (for updates)
	public Screenshot save(Screenshot screenshot) {
		return screenshotRepository.save(screenshot);
	}

	// Convert entity to DTO
	private ScreenshotResponseDTO convertToDTO(Screenshot screenshot) {
		ScreenshotResponseDTO dto = new ScreenshotResponseDTO();
		dto.setId(screenshot.getId());
		dto.setFilename(screenshot.getFilename());
		dto.setRenamedName(screenshot.getRenamedName());
		dto.setOriginalName(screenshot.getOriginalName());
		dto.setSize(screenshot.getSize());
		dto.setHasVoice(screenshot.isHasVoice());
		dto.setCreatedAt(screenshot.getCreatedAt());

		// Set voice URL if exists
		if (screenshot.isHasVoice()) {
			dto.setVoiceUrl("/api/voice/" + screenshot.getId() + "/play/user/" + screenshot.getUser().getId());
		}

		return dto;
	}
}