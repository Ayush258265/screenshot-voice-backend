package com.voiceannotated.screenshot.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class StorageService {

	@Value("${app.storage.path}")
	private String storagePath;

	private Path rootLocation;

	@PostConstruct
	public void initStorage() {
		this.rootLocation = Paths.get(storagePath);
		try {
			if (!Files.exists(rootLocation)) {
				Files.createDirectories(rootLocation);
			}
			Path usersPath = rootLocation.resolve("users");
			if (!Files.exists(usersPath)) {
				Files.createDirectories(usersPath);
			}
			System.out.println("Storage initialized at: " + rootLocation.toAbsolutePath());
		} catch (IOException e) {
			throw new RuntimeException("Could not initialize storage location", e);
		}
	}

	public Path getUserFolder(Long userId) {
		if (rootLocation == null) {
			initStorage();
		}
		Path userFolder = rootLocation.resolve("users").resolve(String.valueOf(userId));
		try {
			if (!Files.exists(userFolder)) {
				Files.createDirectories(userFolder);
			}
			Path screenshotsFolder = userFolder.resolve("screenshots");
			if (!Files.exists(screenshotsFolder)) {
				Files.createDirectories(screenshotsFolder);
			}
			Path voiceFolder = userFolder.resolve("voice");
			if (!Files.exists(voiceFolder)) {
				Files.createDirectories(voiceFolder);
			}
		} catch (IOException e) {
			throw new RuntimeException("Could not create user folder", e);
		}
		return userFolder;
	}

	public String saveScreenshot(Long userId, MultipartFile file, String originalFilename) {
		try {
			Path userFolder = getUserFolder(userId);
			Path screenshotsFolder = userFolder.resolve("screenshots");

			String extension = "";
			if (originalFilename != null && originalFilename.contains(".")) {
				extension = originalFilename.substring(originalFilename.lastIndexOf("."));
			}
			String uniqueFilename = UUID.randomUUID().toString() + extension;

			Path targetPath = screenshotsFolder.resolve(uniqueFilename);
			Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

			return uniqueFilename;
		} catch (IOException e) {
			throw new RuntimeException("Failed to save screenshot file", e);
		}
	}

	public String saveVoiceFile(Long userId, MultipartFile file) {
		try {
			Path userFolder = getUserFolder(userId);
			Path voiceFolder = userFolder.resolve("voice");

			String originalFilename = file.getOriginalFilename();
			String extension = ".wav";
			if (originalFilename != null && originalFilename.contains(".")) {
				extension = originalFilename.substring(originalFilename.lastIndexOf("."));
			}

			String uniqueFilename = UUID.randomUUID().toString() + extension;

			Path targetPath = voiceFolder.resolve(uniqueFilename);
			Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

			return uniqueFilename;
		} catch (IOException e) {
			throw new RuntimeException("Failed to save voice file", e);
		}
	}

	public Resource loadFileAsResource(Long userId, String fileType, String filename) {
		try {
			Path userFolder = getUserFolder(userId);
			Path filePath;

			if ("screenshot".equals(fileType)) {
				filePath = userFolder.resolve("screenshots").resolve(filename);
			} else if ("voice".equals(fileType)) {
				filePath = userFolder.resolve("voice").resolve(filename);
			} else {
				throw new RuntimeException("Invalid file type");
			}

			Resource resource = new UrlResource(filePath.toUri());
			if (resource.exists() && resource.isReadable()) {
				return resource;
			} else {
				throw new RuntimeException("File not found: " + filename);
			}
		} catch (IOException e) {
			throw new RuntimeException("Could not load file", e);
		}
	}

	public boolean deleteFile(Long userId, String fileType, String filename) {
		try {
			Path userFolder = getUserFolder(userId);
			Path filePath;

			if ("screenshot".equals(fileType)) {
				filePath = userFolder.resolve("screenshots").resolve(filename);
			} else if ("voice".equals(fileType)) {
				filePath = userFolder.resolve("voice").resolve(filename);
			} else {
				return false;
			}

			return Files.deleteIfExists(filePath);
		} catch (IOException e) {
			throw new RuntimeException("Could not delete file", e);
		}
	}

	public String getFilePath(Long userId, String fileType, String filename) {
		Path userFolder = getUserFolder(userId);

		if ("screenshot".equals(fileType)) {
			return userFolder.resolve("screenshots").resolve(filename).toString();
		} else if ("voice".equals(fileType)) {
			return userFolder.resolve("voice").resolve(filename).toString();
		}
		return null;
	}
}