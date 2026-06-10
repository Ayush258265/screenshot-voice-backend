package com.voiceannotated.screenshot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voiceannotated.screenshot.entity.Screenshot;
import com.voiceannotated.screenshot.entity.User;

public interface ScreenshotRepository extends JpaRepository<Screenshot, Long> {

	// Find screenshot by user and screenshot id
	Optional<Screenshot> findByIdAndUser(Long id, User user) ;
	
	// Find all screenshots that have voice notes
	Optional<Screenshot> findByUserAndHasVoiceTrue(User user);
	
    // Find by renamed name (partial match for search)
	List<Screenshot> findByUserAndRenamedNameContainingIgnoreCase(User user , String searchTerm) ;
	
	// Find all screenshots for a specific user
    List<Screenshot> findByUserOrderByCreatedAtDesc(User user);
	
}
