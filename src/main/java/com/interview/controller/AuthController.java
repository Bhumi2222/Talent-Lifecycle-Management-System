package com.interview.controller;

import com.interview.dao.ApiResponseDao;
import com.interview.dao.CandidateRegistrationRequestDao;
import com.interview.dao.CandidateRegistrationResponseDao;
import com.interview.dao.LoginRequestDao;
import com.interview.dao.LoginResponseDao;
import com.interview.service.AuthService;
import com.interview.service.RegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthService authService;
    private final RegistrationService registrationService;
    
    @PostMapping("/login")
    public ResponseEntity<ApiResponseDao<LoginResponseDao>> login(
            @Valid @RequestBody LoginRequestDao request) {
        
        log.info("Login request received for email: {}", request.getEmail());
        
        LoginResponseDao response = authService.login(request);
        
        return ResponseEntity.ok(ApiResponseDao.success("Login successful", response));
    }
    
    @PostMapping(value = "/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponseDao<CandidateRegistrationResponseDao>> register(
            @RequestPart("email") String email,
            @RequestPart("password") String password,
            @RequestPart("firstName") String firstName,
            @RequestPart("lastName") String lastName,
            @RequestPart("applicantType") String applicantType,
            @RequestPart(value = "phone", required = false) String phone,
            @RequestPart(value = "address", required = false) String address,
            @RequestPart(value = "city", required = false) String city,
            @RequestPart(value = "state", required = false) String state,
            @RequestPart(value = "country", required = false) String country,
            @RequestPart(value = "zipCode", required = false) String zipCode,
            @RequestPart(value = "linkedinUrl", required = false) String linkedinUrl,
            @RequestPart(value = "portfolioUrl", required = false) String portfolioUrl,
            // Student fields
            @RequestPart(value = "university", required = false) String university,
            @RequestPart(value = "major", required = false) String major,
            @RequestPart(value = "graduationYear", required = false) String graduationYear,
            @RequestPart(value = "currentYear", required = false) String currentYear,
            // Professional fields
            @RequestPart(value = "company", required = false) String company,
            @RequestPart(value = "jobTitle", required = false) String jobTitle,
            @RequestPart("resumeFile") MultipartFile resumeFile) {
        
        log.info("Registration request received for email: {}, applicantType: {}", email, applicantType);
        
        // Build request DAO
        CandidateRegistrationRequestDao request = new CandidateRegistrationRequestDao();
        request.setEmail(email);
        request.setPassword(password);
        request.setFirstName(firstName);
        request.setLastName(lastName);
        request.setApplicantType(applicantType);
        request.setPhone(phone);
        request.setAddress(address);
        request.setCity(city);
        request.setState(state);
        request.setCountry(country);
        request.setZipCode(zipCode);
        request.setLinkedinUrl(linkedinUrl);
        request.setPortfolioUrl(portfolioUrl);
        request.setUniversity(university);
        request.setMajor(major);
        if (graduationYear != null && !graduationYear.isEmpty()) {
            try {
                request.setGraduationYear(Integer.parseInt(graduationYear));
            } catch (NumberFormatException e) {
                log.warn("Invalid graduation year: {}", graduationYear);
            }
        }
        request.setCurrentYear(currentYear);
        request.setCompany(company);
        request.setJobTitle(jobTitle);
        
        CandidateRegistrationResponseDao response = registrationService.registerCandidate(request, resumeFile);
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDao.success("Candidate registered successfully", response));
    }
}

