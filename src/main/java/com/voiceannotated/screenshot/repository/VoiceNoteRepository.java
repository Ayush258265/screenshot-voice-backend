package com.voiceannotated.screenshot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voiceannotated.screenshot.entity.Screenshot;
import com.voiceannotated.screenshot.entity.User;
import com.voiceannotated.screenshot.entity.VoiceNote;

public interface VoiceNoteRepository extends JpaRepository<VoiceNote, Long> {

	// Find voice note by screenshot
	Optional<VoiceNote> findByScreenshot(Screenshot screenshot);

	// Find voice note by screenshot and user
	Optional<VoiceNote> findByScreenshotAndUser(Screenshot screenshot, User user);

	// Check if screenshot has voice note
	boolean existsByScreenshot(Screenshot screenshot);

	// Delete voice note by screenshot
	void deleteByScreenshot(Screenshot screenshot);

}
