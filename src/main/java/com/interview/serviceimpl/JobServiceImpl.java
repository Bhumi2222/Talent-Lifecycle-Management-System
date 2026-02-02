package com.interview.serviceimpl;

import com.interview.dao.JobCreateRequestDao;
import com.interview.dao.JobCreateResponseDao;
import com.interview.dao.JobResponseDao;
import com.interview.entity.jobEntity;
import com.interview.repository.JobRepository;
import com.interview.service.JobService;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    @Override
    public JobCreateResponseDao createJob(JobCreateRequestDao request) {

        jobEntity job = new jobEntity();

      
        BeanUtils.copyProperties(request, job);

        jobEntity savedJob = jobRepository.save(job);

        JobCreateResponseDao response = new JobCreateResponseDao();
        response.setJobId(savedJob.getId());
        response.setMessage("Job created successfully");

        return response;
    }

    @Override
    public List<JobResponseDao> getAllJobs(int page, int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<jobEntity> jobPage = jobRepository.findAll(pageable);

        List<JobResponseDao> result = new ArrayList<>();

        for (jobEntity entity : jobPage.getContent()) {
            JobResponseDao dao = new JobResponseDao();
            
            BeanUtils.copyProperties(entity, dao);

            dao.setJobId(entity.getId());
            dao.setCreatedAt(entity.getCreatedAt());

            result.add(dao);
        }

        return result;
    }
}
    