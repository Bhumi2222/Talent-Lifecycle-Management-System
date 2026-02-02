package com.interview.dao;

import com.interview.entity.jobEntity;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class JobResponseDao {

    private UUID jobId;

    private String companyName;
    private String position;
    private String experienceLevel;
    private String internshipPeriod;
    private String stipend;
    private String packageRange;
    private String jobLocation;
    private String educationCriteria;
    private String jobDescription;
    private String skillsRequired;
    private jobEntity.JobType jobType;

    private Boolean isActive;
    private LocalDateTime createdAt;
}
