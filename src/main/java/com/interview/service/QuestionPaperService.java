package com.interview.service;

import com.interview.dao.QuestionPaperRequestDao;
import com.interview.dao.QuestionPaperResponseDao;

public interface QuestionPaperService {
    QuestionPaperResponseDao createPaper(QuestionPaperRequestDao request);
}
