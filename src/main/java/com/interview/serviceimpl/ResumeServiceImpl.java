package com.interview.serviceimpl;

import com.interview.dao.ApiResponseDao;
import com.interview.dao.ResumeDAO;
import com.interview.entity.ResumeEntity;
import com.interview.entity.UserEntity;
import com.interview.repository.ApplicantProfileRepository;
import com.interview.repository.ResumeRepository;
import com.interview.repository.UserRepository;
import com.interview.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Value;


import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.io.IOException;
import com.interview.util.FileStorageUtil;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepo;
    private final UserRepository userRepo;
    private final ApplicantProfileRepository profileRepo;
    private final FileStorageUtil fileStorageUtil;
    @Value("${resume.storage.max-files}")
    private Integer maxFiles;

    @Override
    @Transactional
    public ApiResponseDao<String> upload(MultipartFile resumeFile, UUID userId, UUID profileId) {

        fileStorageUtil.validateResumeFile(resumeFile);

        UserEntity user=userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        profileRepo.findById(profileId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        List<ResumeEntity> old = resumeRepo.findByUserId(userId);
        old.forEach(r -> r.setIsActive(false));
        resumeRepo.saveAll(old);

        String filePath;
        String fileHash;
    try {
        filePath = fileStorageUtil.storeResumeFile(resumeFile, user.getId());
        fileHash = fileStorageUtil.calculateFileHash(resumeFile);
    } catch (IOException | NoSuchAlgorithmException e) {
        log.error("Error storing resume file", e);
        throw new IllegalArgumentException("Failed to store resume file: " + e.getMessage());
    }

    ResumeEntity resume = new ResumeEntity();
    resume.setUserId(userId);
    resume.setApplicantProfileId(profileId);
    resume.setFileName(filePath.substring(filePath.lastIndexOf('/') + 1));
    resume.setOriginalFileName(resumeFile.getOriginalFilename());
    resume.setFilePath(filePath);
    resume.setFileSize(resumeFile.getSize());
    resume.setMimeType(resumeFile.getContentType());
    resume.setFileHash(fileHash);         
    resume.setIsActive(true);
    resume.setIsParsed(false);
    resume.setParsingStatus("PENDING");

    resumeRepo.save(resume);

    return ApiResponseDao.success("Resume uploaded successfully", null);
    }

    @Override
    public ApiResponseDao<List<ResumeDAO>> getMyResumes(UUID userId) {

        List<ResumeDAO> list = resumeRepo.findByUserId(userId)
                .stream()
                .map(e -> {
                    ResumeDAO d = new ResumeDAO();
                    BeanUtils.copyProperties(e, d);
                    return d;
                    
                })
                .collect(Collectors.toList());

        return ApiResponseDao.success(list);
    }

    @Override
    public ApiResponseDao<List<String>> uploadMultiple(MultipartFile[] resumeFiles, UUID userId, UUID profileId) {

        if (resumeFiles == null || resumeFiles.length == 0) {
            throw new IllegalArgumentException("No resume files provided");
        }

        if (resumeFiles.length > maxFiles) {
            throw new IllegalArgumentException(
                    "Maximum " + maxFiles + " files allowed per upload");
        }

        List<String> storedPaths = new ArrayList<>();

        for (MultipartFile file : resumeFiles) {
            try {
                fileStorageUtil.validateResumeFile(file);
                String filePath = fileStorageUtil.storeResumeFile(file, userId);    

                ResumeEntity resume = new ResumeEntity();
                resume.setUserId(userId);
                resume.setApplicantProfileId(profileId);
                resume.setFilePath(filePath);
                resume.setFileName(filePath.substring(filePath.lastIndexOf('/') + 1));
                resume.setFileHash(fileStorageUtil.calculateFileHash(file));
                 resume.setOriginalFileName(file.getOriginalFilename());
                resume.setFileSize(file.getSize());
                resume.setMimeType(file.getContentType());
                resume.setIsActive(true);         
                resume.setIsParsed(false);
                resume.setParsingStatus("PENDING");

                resumeRepo.save(resume);
                storedPaths.add(filePath);

            } catch (IOException | NoSuchAlgorithmException e) {
                log.error("Error storing resume file: " + file.getOriginalFilename(), e);
                throw new IllegalArgumentException(
                        "Failed to store resume file: " + file.getOriginalFilename() + 
                        " due to " + e.getMessage());
            }
        }

        return ApiResponseDao.success(
                "Multiple resumes uploaded successfully",
                storedPaths
        );
    }


}
