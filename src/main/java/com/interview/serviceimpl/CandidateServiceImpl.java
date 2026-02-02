package com.interview.serviceimpl;

import com.interview.dao.CandidateWithResumesDAO;
import com.interview.dao.ResumeDAO;
import com.interview.entity.ApplicantProfileEntity;
import com.interview.entity.ResumeEntity;
import com.interview.entity.UserEntity;
import com.interview.repository.ApplicantProfileRepository;
import com.interview.repository.ResumeRepository;
import com.interview.repository.UserRepository;
import com.interview.service.CandidateService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CandidateServiceImpl implements CandidateService {

    private final UserRepository userRepository;
    private final ApplicantProfileRepository applicantProfileRepository;
    private final ResumeRepository resumeRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CandidateWithResumesDAO> getAllCandidatesWithResumes(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<ApplicantProfileEntity> profilePage =
                applicantProfileRepository.findAll(pageable);

        List<CandidateWithResumesDAO> result = new ArrayList<>();

        for (ApplicantProfileEntity profile : profilePage.getContent()) {

            
            Optional<UserEntity> userOpt =
                    userRepository.findByIdAndActive(profile.getUserId());

            if (userOpt.isEmpty()) {
                continue; 
            }

            UserEntity user = userOpt.get();

        
            List<ResumeEntity> resumes =
                resumeRepository.findByUserId(user.getId());

            CandidateWithResumesDAO dao = new CandidateWithResumesDAO();
            dao.setUserId(user.getId());
            dao.setEmail(user.getEmail());
            dao.setFirstName(profile.getFirstName());
            dao.setLastName(profile.getLastName());
            dao.setPhone(profile.getPhone());
            
            List<ResumeDAO> resumeDAOs = new ArrayList<>();
            for (ResumeEntity entity : resumes) {
                resumeDAOs.add(mapToResumeDAO(entity));
            }
    
            dao.setResumes(resumeDAOs);
            result.add(dao);
        }

        return result;
    }

    private ResumeDAO mapToResumeDAO(ResumeEntity entity) {

        ResumeDAO dao = new ResumeDAO();
        dao.setId(entity.getId());
        dao.setUserId(entity.getUserId());
        dao.setApplicantProfileId(entity.getApplicantProfileId());
        dao.setFileName(entity.getFileName());
        dao.setOriginalFileName(entity.getOriginalFileName());
        dao.setFilePath(entity.getFilePath());
        dao.setFileSize(entity.getFileSize());
        dao.setMimeType(entity.getMimeType());
        dao.setIsActive(entity.getIsActive());
        dao.setCreatedDtTm(entity.getCreatedAt());

        return dao;
    }
}
