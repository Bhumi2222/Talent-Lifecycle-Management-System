package com.interview.dao;

import java.util.UUID;

import lombok.Data;

@Data
public class McqRequestDao {
    
    private UUID questionPaperId; 
    private String skill;         
    private String question;

    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;

    private String correctOption;  
}
