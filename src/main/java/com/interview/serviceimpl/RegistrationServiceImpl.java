package com.interview.serviceimpl;

import com.interview.dao.CandidateRegistrationRequestDao;
import com.interview.dao.CandidateRegistrationResponseDao;
import com.interview.entity.ApplicantProfileEntity;
import com.interview.entity.CandidateLifecycleEntity;
import com.interview.entity.ResumeEntity;
import com.interview.entity.ResumeParsedDataEntity;
import com.interview.entity.UserEntity;
import com.interview.exception.ErrorCode;
import com.interview.exception.ResumeParsingException;
import com.interview.repository.ApplicantProfileRepository;
import com.interview.repository.CandidateLifecycleRepository;
import com.interview.repository.ResumeParsedDataRepository;
import com.interview.repository.ResumeRepository;
import com.interview.repository.UserRepository;
import com.interview.service.RegistrationService;
import com.interview.service.ResumeParsingService;
import com.interview.util.FileStorageUtil;
import com.interview.util.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class RegistrationServiceImpl implements RegistrationService {
    
    private final UserRepository userRepository;
    private final ApplicantProfileRepository applicantProfileRepository;
    private final ResumeRepository resumeRepository;
    private final ResumeParsedDataRepository resumeParsedDataRepository;
    private final CandidateLifecycleRepository candidateLifecycleRepository;
    private final PasswordEncoder passwordEncoder;
    private final FileStorageUtil fileStorageUtil;
    private final ResumeParsingService resumeParsingService;
    private final ObjectMapper objectMapper;
    private final JwtUtil jwtUtil;
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public CandidateRegistrationResponseDao registerCandidate(
            CandidateRegistrationRequestDao request, MultipartFile resumeFile) {
        
        log.info("Starting candidate registration for email: {}", request.getEmail());
        
        // Step 1: Validate unique email
        if (Boolean.TRUE.equals(userRepository.existsByEmail(request.getEmail()))) {
            log.warn("Registration failed: Email already exists - {}", request.getEmail());
            throw new IllegalArgumentException(ErrorCode.EMAIL_ALREADY_EXISTS.getMessage());
        }
        
        // Step 2: Validate resume file
        if (resumeFile == null || resumeFile.isEmpty()) {
            throw new IllegalArgumentException("Resume file is required");
        }
        fileStorageUtil.validateResumeFile(resumeFile);
        
        // Step 3: Create User with role = APPLICANT
        UserEntity user = new UserEntity();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(UserEntity.UserRole.APPLICANT);
        user.setIsActive(true);
        user = userRepository.save(user);
        log.info("User created with ID: {}", user.getId());
        
        try {
            // Step 4: Create ApplicantProfile
            ApplicantProfileEntity profile = new ApplicantProfileEntity();
            profile.setUserId(user.getId());
            profile.setFirstName(request.getFirstName());
            profile.setLastName(request.getLastName());
            profile.setPhone(request.getPhone());
            profile.setAddress(request.getAddress());
            profile.setCity(request.getCity());
            profile.setState(request.getState());
            profile.setCountry(request.getCountry());
            profile.setZipCode(request.getZipCode());
            profile.setLinkedinUrl(request.getLinkedinUrl());
            profile.setPortfolioUrl(request.getPortfolioUrl());
            
            // Set applicant type and related fields
            if (request.getApplicantType() != null && !request.getApplicantType().isEmpty()) {
                try {
                    profile.setApplicantType(ApplicantProfileEntity.ApplicantType.valueOf(request.getApplicantType()));
                } catch (IllegalArgumentException e) {
                    log.warn("Invalid applicant type: {}", request.getApplicantType());
                }
            }
            
            // Student fields
            profile.setUniversity(request.getUniversity());
            profile.setMajor(request.getMajor());
            profile.setGraduationYear(request.getGraduationYear());
            if (request.getCurrentYear() != null && !request.getCurrentYear().isEmpty()) {
                try {
                    profile.setCurrentYear(ApplicantProfileEntity.CurrentYear.valueOf(request.getCurrentYear()));
                } catch (IllegalArgumentException e) {
                    log.warn("Invalid current year: {}", request.getCurrentYear());
                }
            }
            
            // Professional fields
            profile.setCompany(request.getCompany());
            profile.setJobTitle(request.getJobTitle());
            
            profile = applicantProfileRepository.save(profile);
            log.info("Applicant profile created with ID: {}", profile.getId());
            
            // Step 5: Upload and store resume file
            String filePath;
            String fileHash;
            try {
                filePath = fileStorageUtil.storeResumeFile(resumeFile, user.getId());
                fileHash = fileStorageUtil.calculateFileHash(resumeFile);
            } catch (IOException | NoSuchAlgorithmException e) {
                log.error("Error storing resume file", e);
                throw new IllegalArgumentException("Failed to store resume file: " + e.getMessage());
            }
            
            // Step 6: Create ResumeEntity
            ResumeEntity resume = new ResumeEntity();
            resume.setUserId(user.getId());
            resume.setApplicantProfileId(profile.getId());
            resume.setFileName(filePath.substring(filePath.lastIndexOf('/') + 1));
            resume.setOriginalFileName(resumeFile.getOriginalFilename());
            resume.setFilePath(filePath);
            resume.setFileSize(resumeFile.getSize());
            resume.setMimeType(resumeFile.getContentType());
            resume.setFileHash(fileHash);
            resume.setIsParsed(false);
            resume.setParsingStatus("PENDING");
            resume = resumeRepository.save(resume);
            log.info("Resume entity created with ID: {}", resume.getId());
            
            // Step 7: Call Python Resume Parsing Service
            
            
            // // Step 8: Save parsed resume data
            // ResumeParsedDataEntity parsedDataEntity = new ResumeParsedDataEntity();
            // parsedDataEntity.setResumeId(resume.getId());
            // parsedDataEntity.setParsedName((String) parsedData.get("name"));
            // parsedDataEntity.setParsedEmail((String) parsedData.get("email"));
            // parsedDataEntity.setParsedPhone((String) parsedData.get("phone"));
            // parsedDataEntity.setSkills(convertToString(parsedData.get("skills")));
            // parsedDataEntity.setEducation(convertToString(parsedData.get("education")));
            // parsedDataEntity.setExperience(convertToString(parsedData.get("experience")));
            // parsedDataEntity.setSummary((String) parsedData.get("summary"));
            // parsedDataEntity.setRawParsedData(convertToString(parsedData));
            // parsedDataEntity = resumeParsedDataRepository.save(parsedDataEntity);
            
            // resume.setIsParsed(true);
            // resume.setParsingStatus("COMPLETED");
            // resumeRepository.save(resume);
            // log.info("Parsed resume data saved with ID: {}", parsedDataEntity.getId());
            
            // Step 9: Create CandidateLifecycle with stage = REGISTERED
            CandidateLifecycleEntity lifecycle = new CandidateLifecycleEntity();
            lifecycle.setUserId(user.getId());
            lifecycle.setApplicantProfileId(profile.getId());
            lifecycle.setStage(CandidateLifecycleEntity.CandidateStage.REGISTERED);
            lifecycle.setNotes("Candidate registered successfully");
            lifecycle = candidateLifecycleRepository.save(lifecycle);
            log.info("Candidate lifecycle created with ID: {}", lifecycle.getId());
            
            log.info("Candidate registration completed successfully for email: {}", request.getEmail());
            
            // Generate JWT token for auto-login
            String token = jwtUtil.generateToken(user.getId(), user.getEmail(), user.getRole().name());
            
            return CandidateRegistrationResponseDao.builder()
                    .message("Candidate registered successfully")
                    .token(token)
                    .tokenType("Bearer")
                    .userId(user.getId().toString())
                    .applicantProfileId(profile.getId().toString())
                    .resumeId(resume.getId().toString())
                    .lifecycleId(lifecycle.getId().toString())
                    .user(CandidateRegistrationResponseDao.UserInfoDao.builder()
                            .id(user.getId().toString())
                            .email(user.getEmail())
                            .role(user.getRole().name())
                            .firstName(profile.getFirstName())
                            .lastName(profile.getLastName())
                            .build())
                    .build();
                    
        } catch (Exception e) {
            log.error("Registration failed, rolling back transaction for email: {}", request.getEmail(), e);
            // Transaction will automatically rollback
            throw e;
        }
    }
    
    private String convertToString(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        try {
            // Convert complex objects to JSON string
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            log.warn("Failed to convert object to JSON string, using toString: {}", e.getMessage());
            return obj.toString();
        }
    }
}

