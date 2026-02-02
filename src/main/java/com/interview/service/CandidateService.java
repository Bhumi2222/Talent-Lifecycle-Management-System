package com.interview.service;

import com.interview.dao.CandidateWithResumesDAO;

import java.util.List;


public interface CandidateService {
    List<CandidateWithResumesDAO> getAllCandidatesWithResumes(int page, int size);
}
