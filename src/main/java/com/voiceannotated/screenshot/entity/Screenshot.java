package com.voiceannotated.screenshot.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "screenshots")
public class Screenshot {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@Column(nullable = false)
	private String filename; // stored filename (UUID format)

	@Column(name = "original_name")
	private String originalName;

	@Column(name = "renamed_name")
	private String renamedName; // user-friendly name (optional)

	@Column(nullable = false)
	private String filePath;

	private Long size;

	@Column(name = "has_voice")
	private boolean hasVoice = false;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@PrePersist
	protected void onCreate() {
		createdAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
	}

	protected void onUpdate() {
		updatedAt = LocalDateTime.now();
	}

	public Screenshot() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Screenshot(Long id, User user, String filename, String originalName, String renamedName, String filePath,
			Long size, boolean hasVoice, LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.user = user;
		this.filename = filename;
		this.originalName = originalName;
		this.renamedName = renamedName;
		this.filePath = filePath;
		this.size = size;
		this.hasVoice = hasVoice;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	// Add this constructor to your Screenshot.java class
	public Screenshot(User user, String filename, String filePath) {
		this.user = user;
		this.filename = filename;
		this.filePath = filePath;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getOriginalName() {
		return originalName;
	}

	public void setOriginalName(String originalName) {
		this.originalName = originalName;
	}

	public String getRenamedName() {
		return renamedName;
	}

	public void setRenamedName(String renamedName) {
		this.renamedName = renamedName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public Long getSize() {
		return size;
	}

	public void setSize(Long size) {
		this.size = size;
	}

	public boolean isHasVoice() {
		return hasVoice;
	}

	public void setHasVoice(boolean hasVoice) {
		this.hasVoice = hasVoice;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

}
