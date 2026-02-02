package com.interview.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "jobs", indexes = {
    @Index(name = "idx_job_company_name", columnList = "company_name"),
    @Index(name = "idx_job_location", columnList = "job_location")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class jobEntity extends BaseEntity {

    @Column(name = "company_name", nullable = false, length = 255)
    private String companyName;

    @Column(name = "position", nullable = false, length = 255)
    private String position;

    @Column(name = "experience_level", length = 100)
    private String experienceLevel;

    @Column(name = "internship_period", length = 100)
    private String internshipPeriod;

    @Column(name = "stipend", length = 100)
    private String stipend;

    @Column(name = "package_range", length = 150)
    private String packageRange;

    @Column(name = "job_location", length = 150)
    private String jobLocation;

    @Column(name = "education_criteria", length = 1000)
    private String educationCriteria;

    @Column(name = "job_description", length = 3000)
    private String jobDescription;

    @Column(name = "skills_required", length = 2000)
    private String skillsRequired;

    @Enumerated(EnumType.STRING)
    @Column(name = "job_type", length = 50)
    private JobType jobType;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    public enum JobType {
        INTERNSHIP,
        FULL_TIME,
        CONTRACT
    }
}
