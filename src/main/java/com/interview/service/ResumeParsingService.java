package com.interview.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface ResumeParsingService {
    Map<String, Object> parseResume(MultipartFile resumeFile);
}

