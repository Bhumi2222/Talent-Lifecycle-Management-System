package com.interview.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "mcq_test_attempts", indexes = {
        @Index(name = "idx_attempt_user", columnList = "user_id"),
        @Index(name = "idx_attempt_paper", columnList = "question_paper_id"),
        @Index(name = "idx_attempt_mcq", columnList = "mcq_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestEntity extends BaseEntity {

    @Column(name = "question_paper_id", nullable = false)
    private UUID questionPaperId;

    @Column(name = "mcq_id", nullable = false)
    private UUID mcqId;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "submitted_answer", nullable = false, length = 1)
    private String submittedAnswer;

    @Column(name = "is_correct")
    private Boolean isCorrect;
}
