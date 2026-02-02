package com.interview.entity;

import java.util.UUID;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "mcq_questions", indexes = {
    @Index(name = "idx_mcq_skill", columnList = "skill")
})
@Getter
@Setter
@NoArgsConstructor
public class McqQuestionEntity extends BaseEntity {

    @Column(name = "question_paper_id", nullable = false)
    private UUID questionPaperId;

    @Column(name = "skill", nullable = false, length = 50)
    private String skill;  

    @Column(name = "question", nullable = false, length = 1000)
    private String question;

    @Column(name = "option_a", nullable = false, length = 500)
    private String optionA;

    @Column(name = "option_b", nullable = false, length = 500)
    private String optionB;

    @Column(name = "option_c", nullable = false, length = 500)
    private String optionC;

    @Column(name = "option_d", nullable = false, length = 500)
    private String optionD;

    @Column(name = "correct_option", nullable = false, length = 1)
    private String correctOption;  
    

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
}
