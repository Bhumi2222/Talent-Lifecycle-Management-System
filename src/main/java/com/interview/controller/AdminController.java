package com.interview.controller;

import com.interview.dao.ApiResponseDao;
import com.interview.repository.ApplicantProfileRepository;
import com.interview.repository.CandidateLifecycleRepository;
import com.interview.repository.ResumeRepository;
import com.interview.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/v1/admin")
@RequiredArgsConstructor
public class AdminController {
    
    private final UserRepository userRepository;
    private final ApplicantProfileRepository applicantProfileRepository;
    private final ResumeRepository resumeRepository;
    private final CandidateLifecycleRepository candidateLifecycleRepository;
    
    @GetMapping("/stats")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponseDao<Map<String, Long>>> getStats() {
        log.info("Fetching admin dashboard statistics");
        
        // Count total users (excluding soft-deleted)
        long totalUsers = userRepository.countByIsDeletedFalse();
        
        // Count total candidates (applicants with profiles, excluding soft-deleted)
        long totalCandidates = applicantProfileRepository.countByIsDeletedFalse();
        
        // Count total resumes (excluding soft-deleted)
        long totalResumes = resumeRepository.countByIsDeletedFalse();
        
        // Count active interviews (candidates in INTERVIEW stage, excluding soft-deleted)
        long activeInterviews = candidateLifecycleRepository.findByStage("INTERVIEW").size();
        
        Map<String, Long> stats = new HashMap<>();
        stats.put("totalUsers", totalUsers);
        stats.put("totalCandidates", totalCandidates);
        stats.put("totalResumes", totalResumes);
        stats.put("activeInterviews", activeInterviews);
        
        return ResponseEntity.ok(ApiResponseDao.success("Statistics retrieved successfully", stats));
    }
}

