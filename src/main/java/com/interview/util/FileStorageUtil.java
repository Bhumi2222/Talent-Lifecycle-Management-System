package com.interview.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Slf4j
@Component
public class FileStorageUtil {
    
    @Value("${resume.storage.path}")
    private String storagePath;
    
    @Value("${resume.storage.allowed-types}")
    private String allowedTypes;
    
    @Value("${resume.storage.max-size-mb}")
    private Long maxSizeMb;

    @Value("${resume.storage.max-files}")
    private Integer maxFiles;
    
    private static final long BYTES_PER_MB = 1024 * 1024;
    
    public void validateResumeFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Resume file is required");
        }
        
        // Validate file type
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null) {
            throw new IllegalArgumentException("File name is required");
        }
        
        String fileExtension = getFileExtension(originalFilename).toLowerCase();
        List<String> allowedExtensions = Arrays.asList(allowedTypes.split(","));
        
        if (!allowedExtensions.contains(fileExtension)) {
            throw new IllegalArgumentException(
                String.format("File type '%s' is not allowed. Allowed types: %s", 
                    fileExtension, allowedTypes));
        }
        
        // Validate file size
        long fileSizeBytes = file.getSize();
        long maxSizeBytes = maxSizeMb * BYTES_PER_MB;
        
        if (fileSizeBytes > maxSizeBytes) {
            throw new IllegalArgumentException(
                String.format("File size exceeds maximum allowed size of %d MB", maxSizeMb));
        }
        
        // Validate MIME type
        String contentType = file.getContentType();
        if (contentType == null || !isValidMimeType(contentType)) {
            throw new IllegalArgumentException("Invalid file content type");
            
        }
    }
    
    public String storeResumeFile(MultipartFile file, UUID userId) throws IOException {
        // Create storage directory if it doesn't exist
        Path storageDir = Paths.get(storagePath);
        if (!Files.exists(storageDir)) {
            Files.createDirectories(storageDir);
        }
        
        // Create user-specific directory
        Path userDir = storageDir.resolve(userId.toString());
        if (!Files.exists(userDir)) {
            Files.createDirectories(userDir);
        }
        
        // Generate secure file name
        String originalFilename = file.getOriginalFilename();
        String fileExtension = getFileExtension(originalFilename);
        String secureFileName = generateSecureFileName(fileExtension);
        
        // Store file
        Path targetPath = userDir.resolve(secureFileName);
        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
        
        log.info("Resume file stored: {}", targetPath.toString());
        return targetPath.toString();
    }
    
    public String calculateFileHash(MultipartFile file) throws IOException, NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(file.getBytes());
        
        StringBuilder hexString = new StringBuilder();
        for (byte b : hashBytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        
        return hexString.toString();
    }
    
    private String getFileExtension(String filename) {
        int lastDotIndex = filename.lastIndexOf('.');
        if (lastDotIndex == -1) {
            return "";
        }
        return filename.substring(lastDotIndex + 1);
    }
    
    private String generateSecureFileName(String extension) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String uuid = UUID.randomUUID().toString().substring(0,
             8);
        return String.format("resume_%s_%s.%s", timestamp, uuid, extension);
    }
    
    private boolean isValidMimeType(String contentType) {
        return contentType != null && (
            contentType.equals("application/pdf") ||
            contentType.equals("application/msword") ||
            contentType.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")
        );
    }
    
    public void deleteFile(String filePath) {
        try {
            Path path = Paths.get(filePath);
            if (Files.exists(path)) {
                Files.delete(path);
                log.info("File deleted: {}", filePath);
            }
        } catch (IOException e) {
            log.error("Error deleting file: {}", filePath, e);
        }
    }

    public Path getBaseStoragePath() {
    return Paths.get(storagePath)
            .toAbsolutePath()
            .normalize();
    }
}