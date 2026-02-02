package com.interview.repository;

import com.interview.entity.CandidateLifecycleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CandidateLifecycleRepository extends JpaRepository<CandidateLifecycleEntity, UUID> {
    
    @Query(value = "SELECT * FROM candidate_lifecycle WHERE user_id = :userId AND is_deleted = false ORDER BY created_at DESC LIMIT 1", nativeQuery = true)
    Optional<CandidateLifecycleEntity> findLatestByUserId(@Param("userId") UUID userId);
    
    @Query(value = "SELECT * FROM candidate_lifecycle WHERE applicant_profile_id = :applicantProfileId AND is_deleted = false ORDER BY created_at DESC LIMIT 1", nativeQuery = true)
    Optional<CandidateLifecycleEntity> findLatestByApplicantProfileId(@Param("applicantProfileId") UUID applicantProfileId);
    
    @Query(value = "SELECT * FROM candidate_lifecycle WHERE stage = :stage AND is_deleted = false ORDER BY created_at DESC", nativeQuery = true)
    List<CandidateLifecycleEntity> findByStage(@Param("stage") String stage);
}

