package com.interview.dao;
import com.interview.entity.jobEntity;
import lombok.Data;

@Data
public class JobCreateRequestDao {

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
}
