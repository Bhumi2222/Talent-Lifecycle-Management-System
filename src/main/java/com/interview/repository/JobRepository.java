package com.interview.repository;

import com.interview.entity.jobEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JobRepository extends JpaRepository<jobEntity, UUID> {
}
