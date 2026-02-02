package com.interview.controller;

import com.interview.dao.AdminresumeUserDAO;
import com.interview.dao.ResumeDAO;
import com.interview.service.AdminResumeService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
import java.util.Map;

@RestController
@RequestMapping("/v1/admin")
@RequiredArgsConstructor
public class AdminResumeController {

    private final AdminResumeService adminResumeService;

    @PostMapping(
        value = "/upload-resumes",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<String> uploadResumes(
            @RequestParam("userIds") List<UUID> userIds,
            @RequestParam("files") List<MultipartFile> files
    ) {
        adminResumeService.uploadOneResumePerUser(userIds, files);
        return ResponseEntity.ok("Resumes uploaded successfully");
    }

    @GetMapping("/get-resume")
    public ResponseEntity<Map<String, String>> getResume(
            @RequestParam("resumeId") UUID resumeId) {

        return ResponseEntity.ok(
                adminResumeService.getResumeBase64(resumeId)
        );
    }


     @GetMapping("/latest")
    public ResponseEntity<Page<AdminresumeUserDAO>> getLatestResumes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        PageRequest pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(
                adminResumeService.getAllUsersLatestResumes(pageable)
        );
    }
}


