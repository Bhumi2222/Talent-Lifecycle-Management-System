package com.interview.dao;

import lombok.Data;

@Data
public class QuestionPaperRequestDao {
    private String name;
    private String skill;
    private Integer totalQuestions;
}
