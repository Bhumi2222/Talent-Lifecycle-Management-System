package com.interview.controller;

import com.interview.dao.ApiResponseDao;
import com.interview.dao.CandidateWithResumesDAO;
import com.interview.service.CandidateService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;


import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/candidates")
@RequiredArgsConstructor
public class CandidateController {

    private final CandidateService candidateService;

    @GetMapping("/allresumes")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponseDao<List<CandidateWithResumesDAO>>> getAllCandidatesWithResumes(@RequestParam(defaultValue = "0") int page,
                    @RequestParam(defaultValue = "10") int size) {

        log.info("Fetching all candidates with resumes");

        List<CandidateWithResumesDAO> response =
                candidateService.getAllCandidatesWithResumes(page, size);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponseDao.success("Candidates fetched successfully", response));
    }
}
