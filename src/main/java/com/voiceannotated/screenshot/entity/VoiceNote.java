package com.voiceannotated.screenshot.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "voice_notes")
public class VoiceNote {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// Change from @OneToOne to @ManyToOne
	@ManyToOne
	@JoinColumn(name = "screenshot_id", nullable = false)
	private Screenshot screenshot;

	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@Column(nullable = false)
	private String filename;

	@Column(nullable = false)
	private String filePath;

	private Integer duration;

	@Column(name = "is_user_voice")
	private boolean isUserVoice = true;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	public VoiceNote() {
	}

	public VoiceNote(Screenshot screenshot, User user, String filename, String filePath) {
		this.screenshot = screenshot;
		this.user = user;
		this.filename = filename;
		this.filePath = filePath;
	}

	// Getters
	public Long getId() {
		return id;
	}

	public Screenshot getScreenshot() {
		return screenshot;
	}

	public User getUser() {
		return user;
	}

	public String getFilename() {
		return filename;
	}

	public String getFilePath() {
		return filePath;
	}

	public Integer getDuration() {
		return duration;
	}

	public boolean isUserVoice() {
		return isUserVoice;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	// Setters
	public void setId(Long id) {
		this.id = id;
	}

	public void setScreenshot(Screenshot screenshot) {
		this.screenshot = screenshot;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public void setDuration(Integer duration) {
		this.duration = duration;
	}

	public void setUserVoice(boolean isUserVoice) {
		this.isUserVoice = isUserVoice;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@PrePersist
	protected void onCreate() {
		createdAt = LocalDateTime.now();
	}
}