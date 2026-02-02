package com.interview.controller;

import com.interview.dao.ApiResponseDao;
import com.interview.dao.QuestionPaperRequestDao;
import com.interview.dao.QuestionPaperResponseDao;
import com.interview.service.QuestionPaperService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/questionPapers")
@RequiredArgsConstructor
public class QuestionPaperController {

    private final QuestionPaperService questionPaperService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponseDao<QuestionPaperResponseDao>> createQuestionPaper(
            @RequestBody QuestionPaperRequestDao request) {

        log.info("Creating question paper for skill {}", request.getSkill());

        QuestionPaperResponseDao response =
                questionPaperService.createPaper(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDao.success(
                        "Question paper created successfully",
                        response
                ));
    }
}
