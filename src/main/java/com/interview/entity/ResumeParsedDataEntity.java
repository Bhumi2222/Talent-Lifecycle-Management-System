package com.interview.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "resume_parsed_data", indexes = {
    @Index(name = "idx_parsed_resume_id", columnList = "resume_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResumeParsedDataEntity extends BaseEntity {
    
    @Column(name = "resume_id", nullable = false, unique = true, columnDefinition = "UUID")
    private UUID resumeId;
    
    @Column(name = "parsed_name", length = 200)
    private String parsedName;
    
    @Column(name = "parsed_email", length = 255)
    private String parsedEmail;
    
    @Column(name = "parsed_phone", length = 20)
    private String parsedPhone;
    
    @Column(name = "skills", columnDefinition = "TEXT")
    private String skills; // JSON array or comma-separated
    
    @Column(name = "education", columnDefinition = "TEXT")
    private String education; // JSON array
    
    @Column(name = "experience", columnDefinition = "TEXT")
    private String experience; // JSON array
    
    @Column(name = "summary", columnDefinition = "TEXT")
    private String summary;
    
    @Column(name = "raw_parsed_data", columnDefinition = "TEXT")
    private String rawParsedData; // Full JSON response from parser
}

