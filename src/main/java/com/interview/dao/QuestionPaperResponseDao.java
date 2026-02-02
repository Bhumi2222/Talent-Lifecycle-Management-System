package com.interview.dao;

import lombok.Data;

import java.util.UUID;

@Data
public class QuestionPaperResponseDao {
    private UUID id;
    private String name;
    private String skill;
    private Integer totalQuestions;
}
