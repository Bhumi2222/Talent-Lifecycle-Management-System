package com.interview.controller;

import com.interview.dao.ApiResponseDao;
import com.interview.dao.McqRequestDao;
import com.interview.dao.McqResponseDao;
import com.interview.service.McqService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/mcq")
@RequiredArgsConstructor
public class McqQuestionController {
   
    private final McqService mcqService;

    @PostMapping("/save")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponseDao<String>> createQues(
            @RequestBody McqRequestDao request) {

        log.info("Creating MCQ question for skill {}", request.getSkill());

        mcqService.createQuestion(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDao.success("MCQ question created successfully"));
    }

    @GetMapping("/by-ppr")
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public ResponseEntity<ApiResponseDao<List<McqResponseDao>>> getQuestionsByPaper(
    @RequestParam("paperId") UUID paperId) {

    log.info("Fetching MCQs for paper {}", paperId);

    List<McqResponseDao> questions =
            mcqService.getQuestionsByPaper(paperId);

    return ResponseEntity.ok(
            ApiResponseDao.success("Questions fetched successfully", questions)
    );
}
}
