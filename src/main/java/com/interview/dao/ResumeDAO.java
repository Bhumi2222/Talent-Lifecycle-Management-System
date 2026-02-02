package com.interview.dao;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class ResumeDAO {

    private UUID id;
    private UUID userId;
    private UUID applicantProfileId;

    private String fileName;
    private String originalFileName;
    private String filePath;
    private Long fileSize;
    private String mimeType;

    private Boolean isActive;
    private LocalDateTime createdDtTm;
}
