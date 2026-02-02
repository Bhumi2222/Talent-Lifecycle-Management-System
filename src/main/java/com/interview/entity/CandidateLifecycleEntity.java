package com.interview.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "candidate_lifecycle", indexes = {
    @Index(name = "idx_lifecycle_user_id", columnList = "user_id"),
    @Index(name = "idx_lifecycle_applicant_profile_id", columnList = "applicant_profile_id"),
    @Index(name = "idx_lifecycle_stage", columnList = "stage")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CandidateLifecycleEntity extends BaseEntity {
    
    @Column(name = "user_id", nullable = false, columnDefinition = "UUID")
    private UUID userId;
    
    @Column(name = "applicant_profile_id", nullable = false, columnDefinition = "UUID")
    private UUID applicantProfileId;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "stage", nullable = false, length = 50)
    private CandidateStage stage;
    
    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
    
    @Column(name = "assigned_to", length = 255)
    private String assignedTo; 
    
    public enum CandidateStage {
        REGISTERED,
        SCREENING,
        INTERVIEW,
        OFFER,
        HIRED,
        REJECTED,
        ON_HOLD
    }
}

