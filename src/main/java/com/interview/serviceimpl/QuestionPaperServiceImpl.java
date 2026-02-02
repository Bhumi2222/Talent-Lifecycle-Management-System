package com.interview.serviceimpl;

import com.interview.dao.QuestionPaperRequestDao;
import com.interview.dao.QuestionPaperResponseDao;
import com.interview.entity.QuestionPaperEntity;
import com.interview.repository.QuestionPaperRepository;
import com.interview.service.QuestionPaperService;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class QuestionPaperServiceImpl implements QuestionPaperService {

    private final QuestionPaperRepository questionPaperRepository;

    @Override
    public QuestionPaperResponseDao createPaper(
            QuestionPaperRequestDao request) {

        QuestionPaperEntity entity = new QuestionPaperEntity();
        BeanUtils.copyProperties(request, entity);

        QuestionPaperEntity saved =
                questionPaperRepository.save(entity);

        QuestionPaperResponseDao response =
                new QuestionPaperResponseDao();
        BeanUtils.copyProperties(saved, response);

        return response;
    }
}
