package com.interview.repository;

import com.interview.entity.McqQuestionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
@Repository
public interface McqQuestion extends JpaRepository<McqQuestionEntity, UUID> {

    List<McqQuestionEntity>
        findByQuestionPaperIdAndIsActive(UUID questionPaperId, Boolean isActive);
}

