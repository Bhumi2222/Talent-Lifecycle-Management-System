package com.interview.repository;

import com.interview.entity.QuestionPaperEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QuestionPaperRepository extends JpaRepository<QuestionPaperEntity, UUID> {
}
