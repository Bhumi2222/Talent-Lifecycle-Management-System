package com.interview.serviceimpl;

import com.interview.dao.AdminresumeUserDAO;
import com.interview.dao.ResumeDAO;
import com.interview.entity.ResumeEntity;
import com.interview.repository.ApplicantProfileRepository;
import com.interview.repository.ResumeRepository;
import com.interview.repository.UserRepository;
import com.interview.service.AdminResumeService;
import com.interview.util.FileStorageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;


import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AdminResumeServiceImpl implements AdminResumeService {

    private final UserRepository userRepository;
    private final ResumeRepository resumeRepository;
    private final FileStorageUtil fileStorageUtil;
    private final ApplicantProfileRepository applicantProfileRepository;

    @Override
    public void uploadOneResumePerUser(List<UUID> userIds,List<MultipartFile> files) {

    if (userIds == null || files == null) {
        throw new IllegalArgumentException("UserIds or files missing");
    }

    for (int i = 0; i < userIds.size(); i++) {

        UUID userId = userIds.get(i);
        MultipartFile file = files.get(i);

        if (!userRepository.existsById(userId)) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        var applicantProfile = applicantProfileRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Applicant profile not found for user: " + userId
                        )
                );

        fileStorageUtil.validateResumeFile(file);

        String filePath;
        try {
            filePath = fileStorageUtil.storeResumeFile(file, userId);
        } catch (Exception e) {
            log.error("Resume upload failed for user {}", userId, e);
            throw new RuntimeException("Resume upload failed");
        }

        ResumeEntity resume = new ResumeEntity();
        resume.setUserId(userId);
        resume.setApplicantProfileId(applicantProfile.getId()); // ⭐ FIX
        resume.setFilePath(filePath);
        resume.setFileName(file.getOriginalFilename());
        resume.setOriginalFileName(file.getOriginalFilename());
        resume.setFileSize(file.getSize());
        resume.setMimeType(file.getContentType());
        resume.setIsActive(true);
        resume.setIsParsed(false);
        resume.setParsingStatus("PENDING");

        resumeRepository.save(resume);
    }
}



    @Override
    public Map<String, String> getResumeBase64(UUID resumeId) {

        ResumeEntity resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new IllegalArgumentException("Resume not found"));

        Path filePath = Paths.get(resume.getFilePath())
                .toAbsolutePath()
                .normalize();

        Path basePath = fileStorageUtil.getBaseStoragePath();

        if (!filePath.startsWith(basePath)) {
            throw new SecurityException("Unauthorized file access");
        }

        try {
            byte[] fileBytes = Files.readAllBytes(filePath);
            String base64Data = Base64.getEncoder().encodeToString(fileBytes);

            Map<String, String> response = new HashMap<>();
            response.put("fileName", resume.getOriginalFileName());
            response.put("mimeType", resume.getMimeType());
            response.put("base64", base64Data);

            return response;

        } catch (Exception e) {
            log.error("Failed to read resume {}", resumeId, e);
            throw new RuntimeException("Error reading resume file");
        }
    }


    @Override
    public Page<AdminresumeUserDAO> getAllUsersLatestResumes(Pageable pageable) {

        Page<Object[]> page =
                resumeRepository.findLatestResumeWithUser(pageable);

        return page.map(row -> {
            AdminresumeUserDAO dto = new AdminresumeUserDAO();

           dto.setResumeId(row[0] != null ? UUID.fromString(row[0].toString()) : null);
            dto.setUserId(row[1] != null ? UUID.fromString(row[1].toString()) : null);
            dto.setOriginalFileName(row[2] != null ? (String) row[2] : null);
            dto.setCreatedAt(row[3] != null ? ((Timestamp) row[3]).toLocalDateTime() : null);
            dto.setFirstName(row[4] != null ? (String) row[4] : null);
            dto.setLastName(row[5] != null ? (String) row[5] : null);


            return dto;
        });
    }
}



