package com.interview.dao;

import lombok.Data;

import java.util.UUID;

@Data
public class McqResponseDao {
    private UUID id;
    private String question;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
}
