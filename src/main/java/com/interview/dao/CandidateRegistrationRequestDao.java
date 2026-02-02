package com.interview.dao;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CandidateRegistrationRequestDao {
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;
    
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;
    
    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 100, message = "First name must be between 2 and 100 characters")
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 100, message = "Last name must be between 2 and 100 characters")
    private String lastName;
    
    private String phone;
    
    private String address;
    
    private String city;
    
    private String state;
    
    private String country;
    
    private String zipCode;
    
    private String linkedinUrl;
    
    private String portfolioUrl;
    
    private String applicantType; // STUDENT or PROFESSIONAL
    
    // Student fields
    private String university;
    private String major;
    private Integer graduationYear;
    private String currentYear; // FRESHMAN, SOPHOMORE, JUNIOR, SENIOR, GRADUATE
    
    // Professional fields
    private String company;
    private String jobTitle;
    
    // Resume file - will be handled separately in controller
    private MultipartFile resumeFile;
}

