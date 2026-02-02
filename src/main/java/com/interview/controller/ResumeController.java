package com.interview.controller;

import com.interview.dao.AdminBulkResumeUploadRequest;
import com.interview.dao.ApiResponseDao;
import com.interview.dao.ResumeDAO;
import com.interview.entity.UserEntity;
import com.interview.repository.ApplicantProfileRepository;
import com.interview.repository.UserRepository;
import com.interview.service.AdminResumeService;
import com.interview.service.ResumeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.UUID;


@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;
    private final UserRepository userRepository;
    private final ApplicantProfileRepository applicantProfileRepository;
    private final AdminResumeService adminResumeService;

    @PostMapping("/upload")
    public ApiResponseDao<String> uploadResume(
            @RequestParam("resumeFile") MultipartFile resumeFile) {

        UserEntity user = getLoggedInUser();

        UUID profileId = applicantProfileRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Applicant profile not found"))
                .getId();

        return resumeService.upload(resumeFile, user.getId(), profileId);
    }

    @GetMapping("/my")
    public ApiResponseDao<List<ResumeDAO>> getMyResumes() {

        UserEntity user = getLoggedInUser();
        return resumeService.getMyResumes(user.getId());
    }

    private UserEntity getLoggedInUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName(); 
        

        return userRepository.findByEmailAndActive(email)
                .orElseThrow(() -> new RuntimeException("User not active or not found"));
    }

    @PostMapping("/upload-multiple")
    public ApiResponseDao<List<String>> uploadMultipleResumes(
        @RequestParam("resumeFiles") MultipartFile[] resumeFiles) {

    UserEntity user = getLoggedInUser();

    UUID profileId = applicantProfileRepository.findByUserId(user.getId())
            .orElseThrow(() -> new RuntimeException("Applicant profile not found"))
            .getId();

    return resumeService.uploadMultiple(
            resumeFiles,
            user.getId(),
            profileId
    );
    }

}
