package com.interview.service;

import com.interview.dao.CandidateRegistrationRequestDao;
import com.interview.dao.CandidateRegistrationResponseDao;
import org.springframework.web.multipart.MultipartFile;

public interface RegistrationService {
    CandidateRegistrationResponseDao registerCandidate(CandidateRegistrationRequestDao request, MultipartFile resumeFile);
}

