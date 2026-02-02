package com.interview.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "applicant_profiles", indexes = {
    @Index(name = "idx_applicant_user_id", columnList = "user_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicantProfileEntity extends BaseEntity {
    
    @Column(name = "user_id", nullable = false, unique = true, columnDefinition = "UUID")
    private UUID userId;
    
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;
    
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;
    
    @Column(name = "phone", length = 20)
    private String phone;
    
    @Column(name = "address", length = 500)
    private String address;
    
    @Column(name = "city", length = 100)
    private String city;
    
    @Column(name = "state", length = 100)
    private String state;
    
    @Column(name = "country", length = 100)
    private String country;
    
    @Column(name = "zip_code", length = 20)
    private String zipCode;
    
    @Column(name = "linkedin_url", length = 255)
    private String linkedinUrl;
    
    @Column(name = "portfolio_url", length = 255)
    private String portfolioUrl;
    
    @Column(name = "applicant_type", length = 50)
    private ApplicantType applicantType;
    
    @Column(name = "university", length = 255)
    private String university;
    
    @Column(name = "major", length = 255)
    private String major;
    
    @Column(name = "graduation_year")
    private Integer graduationYear;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "current_year", length = 50)
    private CurrentYear currentYear;
    
    @Column(name = "company", length = 255)
    private String company;
    
    @Column(name = "job_title", length = 255)
    private String jobTitle;
    
    public enum ApplicantType {
        STUDENT,
        PROFESSIONAL
    }
    
    public enum CurrentYear {
        FRESHMAN,
        SOPHOMORE,
        JUNIOR,
        SENIOR,
        GRADUATE
    }
}

