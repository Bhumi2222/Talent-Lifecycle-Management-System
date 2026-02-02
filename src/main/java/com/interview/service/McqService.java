package com.interview.service;

import java.util.List;
import java.util.UUID;

import com.interview.dao.McqRequestDao;
import com.interview.dao.McqResponseDao;

public interface McqService {

    void createQuestion(McqRequestDao request);

    List<McqResponseDao> getQuestionsByPaper(UUID paperId);
}
