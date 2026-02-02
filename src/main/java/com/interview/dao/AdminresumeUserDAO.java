package com.interview.dao;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;



@Data
public class AdminresumeUserDAO {

   private UUID resumeId;
    private UUID userId;
    private String originalFileName;
    private LocalDateTime createdAt;

    // From applicant_profiles table
    private String firstName;
    private String lastName;
}
