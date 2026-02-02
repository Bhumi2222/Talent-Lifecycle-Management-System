package com.interview.dao;

import lombok.Data;

import java.util.UUID;

@Data
public class JobCreateResponseDao {

    private UUID jobId;
    private String message;
}
