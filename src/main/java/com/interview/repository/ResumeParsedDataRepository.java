package com.interview.repository;

import com.interview.entity.ResumeParsedDataEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ResumeParsedDataRepository extends JpaRepository<ResumeParsedDataEntity, UUID> {
    
    @Query(value = "SELECT * FROM resume_parsed_data WHERE resume_id = :resumeId AND is_deleted = false LIMIT 1", nativeQuery = true)
    Optional<ResumeParsedDataEntity> findByResumeId(@Param("resumeId") UUID resumeId);
}

