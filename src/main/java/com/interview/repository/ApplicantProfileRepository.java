package com.interview.repository;

import com.interview.entity.ApplicantProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ApplicantProfileRepository extends JpaRepository<ApplicantProfileEntity, UUID> {
    
    @Query(value = "SELECT COUNT(*) FROM applicant_profiles WHERE is_deleted = false", nativeQuery = true)
    long countByIsDeletedFalse();
    
    @Query(value = "SELECT * FROM applicant_profiles WHERE user_id = :userId AND is_deleted = false LIMIT 1", nativeQuery = true)
    Optional<ApplicantProfileEntity> findByUserId(@Param("userId") UUID userId);
}

