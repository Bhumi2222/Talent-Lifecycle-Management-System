package com.interview.controller;

import com.interview.dao.ApiResponseDao;
import com.interview.dao.LoginResponseDao;
import com.interview.entity.ApplicantProfileEntity;
import com.interview.entity.UserEntity;
import com.interview.repository.ApplicantProfileRepository;
import com.interview.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/v1/user")
@RequiredArgsConstructor
public class UserController {
    
    private final UserRepository userRepository;
    private final ApplicantProfileRepository applicantProfileRepository;
    
    @GetMapping("/me")
    public ResponseEntity<ApiResponseDao<LoginResponseDao.UserInfoDao>> getCurrentUser(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            return ResponseEntity.status(401).build();
        }
        
        String email = authentication.getName();
        log.info("Fetching current user for email: {}", email);
        
        UserEntity user = userRepository.findByEmailAndActive(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        LoginResponseDao.UserInfoDao.UserInfoDaoBuilder userInfoBuilder = LoginResponseDao.UserInfoDao.builder()
                .id(user.getId().toString())
                .email(user.getEmail())
                .role(user.getRole().name());
        
        // Get applicant profile if exists
        Optional<ApplicantProfileEntity> profileOpt = applicantProfileRepository.findByUserId(user.getId());
        if (profileOpt.isPresent()) {
            ApplicantProfileEntity profile = profileOpt.get();
            userInfoBuilder.firstName(profile.getFirstName())
                    .lastName(profile.getLastName());
        }
        
        return ResponseEntity.ok(ApiResponseDao.success("User retrieved successfully", userInfoBuilder.build()));
    }
}

