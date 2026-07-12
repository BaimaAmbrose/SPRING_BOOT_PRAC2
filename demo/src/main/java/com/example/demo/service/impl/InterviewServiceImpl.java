package com.example.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.InterviewCreateResponse;
import com.example.demo.entity.Interview;
import com.example.demo.mapper.InterviewMapper;
import com.example.demo.service.InterviewService;
import com.example.demo.vo.InterviewResponse;

@Service
public class InterviewServiceImpl implements InterviewService {

    private final InterviewMapper interviewMapper;

    public InterviewServiceImpl(InterviewMapper interviewMapper) {
        this.interviewMapper = interviewMapper;
    }

    @Override
    public List<InterviewResponse> listInterviews() {
        return interviewMapper.selectList().stream().map(this::toResponse).toList();
    }

    @Override
    public InterviewResponse getInterviewById(Long id) {
        return interviewMapper.selectById(id).map(this::toResponse).orElse(null);
    }

    @Override
    public InterviewResponse createInterview(InterviewCreateResponse request) {
        if (request.getCompanyId() == null) {
            throw new IllegalArgumentException("companyId cannot be blank");

        }

        if (request.getInterviewRound() == null || request.getInterviewRound().isBlank()) {
            throw new IllegalArgumentException("interviewRound cannot be blank");
        }

        Interview interview = new Interview();
        interview.setCompanyId(request.getCompanyId());
        interview.setInterviewRound(request.getInterviewRound());
        interview.setInterviewDate(request.getInterviewDate());
        interview.setInterviewType(request.getInterviewType());
        interview.setResult("Pending");
        interview.setNote(request.getNote());

        Interview savedInterview = interviewMapper.insert(interview);
        return toResponse(savedInterview);

    }

    private InterviewResponse toResponse(Interview interview) {
        return new InterviewResponse(interview.getId(), interview.getCompanyId(), interview.getInterviewRound(), interview.getInterviewDate(), interview.getInterviewType(), interview.getResult(), interview.getNote());
    }

}
