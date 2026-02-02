package com.interview.service;

import java.util.List;

import com.interview.dao.JobCreateRequestDao;
import com.interview.dao.JobCreateResponseDao;
import com.interview.dao.JobResponseDao;

public interface JobService {

    JobCreateResponseDao createJob(JobCreateRequestDao request);

    List<JobResponseDao> getAllJobs(int page, int size);
}
