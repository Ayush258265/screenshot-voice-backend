package com.voiceannotated.screenshot.dto;

import java.time.LocalDateTime;

public class ScreenshotResponseDTO {

	private Long id;
	private String filename;
	private String renamedName;
	private String originalName;
	private Long size;
	private boolean hasVoice;
	private LocalDateTime createdAt;
	private String voiceUrl; // optional, for playback

	public ScreenshotResponseDTO() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getRenamedName() {
		return renamedName;
	}

	public void setRenamedName(String renamedName) {
		this.renamedName = renamedName;
	}

	public String getOriginalName() {
		return originalName;
	}

	public void setOriginalName(String originalName) {
		this.originalName = originalName;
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

	public String getVoiceUrl() {
		return voiceUrl;
	}

	public void setVoiceUrl(String voiceUrl) {
		this.voiceUrl = voiceUrl;
	}
}