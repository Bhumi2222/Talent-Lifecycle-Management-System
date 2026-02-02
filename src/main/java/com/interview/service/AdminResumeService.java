package com.interview.service;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.interview.dao.AdminresumeUserDAO;
import java.util.List;
import java.util.UUID;
import java.util.Map;

public interface AdminResumeService {

    void uploadOneResumePerUser(
            List<UUID> userIds,
            List<MultipartFile> files
    );

    Map<String, String> getResumeBase64(UUID resumeId);

    Page<AdminresumeUserDAO> getAllUsersLatestResumes(Pageable pageable);


}
