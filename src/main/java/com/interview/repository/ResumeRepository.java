package com.interview.repository;

import com.interview.entity.ResumeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ResumeRepository extends JpaRepository<ResumeEntity, UUID> {
    
    @Query(value = "SELECT COUNT(*) FROM resumes WHERE is_deleted = false", nativeQuery = true)
    long countByIsDeletedFalse();
    
    @Query(value = "SELECT * FROM resumes WHERE user_id = :userId AND is_deleted = false ORDER BY created_at DESC", nativeQuery = true)
    List<ResumeEntity> findByUserId(@Param("userId") UUID userId);
    
    @Query(value = "SELECT * FROM resumes WHERE applicant_profile_id = :applicantProfileId AND is_deleted = false ORDER BY created_at DESC", nativeQuery = true)
    List<ResumeEntity> findByApplicantProfileId(@Param("applicantProfileId") UUID applicantProfileId);
    
    @Query(value = "SELECT * FROM resumes WHERE id = :id AND user_id = :userId AND is_deleted = false LIMIT 1", nativeQuery = true)
    Optional<ResumeEntity> findByIdAndUserId(@Param("id") UUID id, @Param("userId") UUID userId);

    @Query(
    value = """
        SELECT 
            r.id As resume_id,
            r.user_id As user_id,
            r.original_file_name,
            r.created_at,
            ap.first_name,
            ap.last_name
        FROM resumes r
        JOIN applicant_profiles ap
            ON ap.user_id = r.user_id
        JOIN (
            SELECT user_id, MAX(created_at) AS latest_created
            FROM resumes
            WHERE is_active = true
            GROUP BY user_id
        ) latest
          ON r.user_id = latest.user_id
         AND r.created_at = latest.latest_created
        WHERE r.is_active = true
        ORDER BY r.created_at DESC
    """,
    countQuery = """
        SELECT COUNT(DISTINCT user_id)
        FROM resumes
        WHERE is_active = true
    """,
    nativeQuery = true
)
Page<Object[]> findLatestResumeWithUser(Pageable pageable);
}