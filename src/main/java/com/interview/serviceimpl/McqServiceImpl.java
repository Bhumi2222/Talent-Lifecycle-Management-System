package com.interview.serviceimpl;

import com.interview.dao.McqRequestDao;
import com.interview.dao.McqResponseDao;
import com.interview.entity.McqQuestionEntity;
import com.interview.repository.McqQuestion;
import com.interview.service.McqService;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class McqServiceImpl implements McqService {

    private final McqQuestion mcqQuestionRepository; 

    @Override
    public void createQuestion(McqRequestDao request) {
        McqQuestionEntity entity = new McqQuestionEntity();
        BeanUtils.copyProperties(request, entity);
        entity.setIsActive(true);
        mcqQuestionRepository.save(entity);
    }


    @Override
    public List<McqResponseDao> getQuestionsByPaper(UUID paperId) {

        return mcqQuestionRepository
                .findByQuestionPaperIdAndIsActive(paperId, true)
                .stream()
                .map(q -> {
                    McqResponseDao dao = new McqResponseDao();
                    BeanUtils.copyProperties(q, dao);
                    return dao;
                })
                .collect(Collectors.toList());
    }
}
