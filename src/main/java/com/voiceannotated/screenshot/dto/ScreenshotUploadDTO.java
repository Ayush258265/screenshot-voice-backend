package com.voiceannotated.screenshot.dto;

import org.springframework.web.multipart.MultipartFile;

public class ScreenshotUploadDTO {
	
    private MultipartFile screenshot;
    private MultipartFile voice; // optional
    private Boolean isUserVoice; // true = user mic, false = system audio
    private String renamedName; // optional user-friendly name
    
    public ScreenshotUploadDTO() {}
    
    public MultipartFile getScreenshot() {
        return screenshot;
    }
    
    public void setScreenshot(MultipartFile screenshot) {
        this.screenshot = screenshot;
    }
    
    public MultipartFile getVoice() {
        return voice;
    }
    
    public void setVoice(MultipartFile voice) {
        this.voice = voice;
    }
    
    public Boolean getIsUserVoice() {
        return isUserVoice;
    }
    
    public void setIsUserVoice(Boolean isUserVoice) {
        this.isUserVoice = isUserVoice;
    }
    
    public String getRenamedName() {
        return renamedName;
    }
    
    public void setRenamedName(String renamedName) {
        this.renamedName = renamedName;
    }
}