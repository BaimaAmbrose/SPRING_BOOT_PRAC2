package com.example.demo.service;

import java.util.List;

import com.example.demo.DTO.InterviewCreateResponse;
import com.example.demo.vo.InterviewResponse;

public interface InterviewService {

    List<InterviewResponse> listInterviews();

    InterviewResponse getInterviewById(Long id);

    InterviewResponse createInterview(InterviewCreateResponse request);

}
