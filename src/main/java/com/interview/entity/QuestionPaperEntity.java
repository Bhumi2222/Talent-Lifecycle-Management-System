package com.interview.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "question_papers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class QuestionPaperEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String name;  

    @Column(nullable = false)
    private String skill; 

    @Column(nullable = false)
    private Integer totalQuestions;

    @Column(nullable = false)
    private Boolean isActive = true;
}
