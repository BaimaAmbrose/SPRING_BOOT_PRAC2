package com.example.demo.controller;

import java.util.List;

import com.example.demo.DTO.InterviewCreateResponse;
import com.example.demo.service.InterviewService;
import com.example.demo.vo.InterviewResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;

    }

    @GetMapping("/interviews")
    public List<InterviewResponse> listInterviews() {
        return interviewService.listInterviews();
    }

    @GetMapping("/interviews/{id}")
    public InterviewResponse getInterviewById(@PathVariable Long id) {
        return interviewService.getInterviewById(id);
    }

    @PostMapping("/interviews")
    public InterviewResponse createInterview(@RequestBody InterviewCreateResponse request) {
        return  interviewService.createInterview(request);
    }

}
