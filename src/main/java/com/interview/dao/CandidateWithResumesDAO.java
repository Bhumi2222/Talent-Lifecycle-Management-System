package com.interview.dao;

import lombok.Data;
import java.util.List;
import java.util.UUID;

@Data
public class CandidateWithResumesDAO {

    private UUID userId;
    private String email;

    private String firstName;
    private String lastName;
    private String phone;

    private List<ResumeDAO> resumes;
}
