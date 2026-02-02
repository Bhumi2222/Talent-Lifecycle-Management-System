package com.interview.service;

import com.interview.dao.ApiResponseDao;
import com.interview.dao.ResumeDAO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

public interface ResumeService {

    ApiResponseDao<String> upload(MultipartFile file, UUID userId, UUID profileId);

    ApiResponseDao<List<ResumeDAO>> getMyResumes(UUID userId);

      ApiResponseDao<List<String>> uploadMultiple(
            MultipartFile[] resumeFiles,
            UUID userId,
            UUID profileId
    );
}
