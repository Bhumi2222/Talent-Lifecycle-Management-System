package com.interview.controller;

import com.interview.dao.ApiResponseDao;
import com.interview.dao.JobCreateRequestDao;
import com.interview.dao.JobCreateResponseDao;
import com.interview.dao.JobResponseDao;
import com.interview.service.
JobService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/admin/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @PostMapping("/JD")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponseDao<JobCreateResponseDao>> createJob(
            @RequestBody JobCreateRequestDao request) {

        log.info("Admin creating job description");

        JobCreateResponseDao response =
                jobService.createJob(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDao.success("Job created successfully", response));
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponseDao<List<JobResponseDao>>> getAllJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        log.info("Fetching all job descriptions");

        List<JobResponseDao> response =
                jobService.getAllJobs(page, size);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponseDao.success("Jobs fetched successfully", response));
    }
}
