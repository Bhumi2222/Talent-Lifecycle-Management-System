package com.interview.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "resumes", indexes = {
    @Index(name = "idx_resume_user_id", columnList = "user_id"),
    @Index(name = "idx_resume_applicant_profile_id", columnList = "applicant_profile_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResumeEntity extends BaseEntity {
    
    @Column(name = "user_id", nullable = false, columnDefinition = "UUID")
    private UUID userId;
    
    @Column(name = "applicant_profile_id", nullable = false, columnDefinition = "UUID")
    private UUID applicantProfileId;
    
    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;
    
    @Column(name = "original_file_name", nullable = false, length = 255)
    private String originalFileName;
    
    @Column(name = "file_path", nullable = false, length = 500)
    private String filePath;
    
    @Column(name = "file_size", nullable = false)
    private Long fileSize;
    
    @Column(name = "mime_type", nullable = false, length = 100)
    private String mimeType;
    
    @Column(name = "file_hash", length = 64)
    private String fileHash;
    
    @Column(name = "is_parsed", nullable = false)
    private Boolean isParsed = false;
    
    @Column(name = "parsing_status", length = 50)
    private String parsingStatus;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
}

