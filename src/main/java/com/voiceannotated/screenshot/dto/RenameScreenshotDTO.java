package com.voiceannotated.screenshot.dto;

public class RenameScreenshotDTO {

	private Long userId;
	private Long screenshotId;
	private String newName;

	public RenameScreenshotDTO() {
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getScreenshotId() {
		return screenshotId;
	}

	public void setScreenshotId(Long screenshotId) {
		this.screenshotId = screenshotId;
	}

	public String getNewName() {
		return newName;
	}

	public void setNewName(String newName) {
		this.newName = newName;
	}
}