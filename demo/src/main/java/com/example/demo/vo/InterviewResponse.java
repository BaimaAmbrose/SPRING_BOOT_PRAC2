package com.example.demo.vo;

public class InterviewResponse {

    private Long id;
    private Long companyId;
    private String interviewRound;
    private String interviewDate;
    private String interviewType;
    private String result;
    private String note;

    public InterviewResponse(Long id, Long companyId, String interviewRound, String interviewDate, String interviewType, String result, String note) {
        this.id = id;
        this.companyId = companyId;
        this.interviewRound = interviewRound;
        this.interviewDate = interviewDate;
        this.interviewType = interviewType;
        this.result = result;
        this.note = note;
    }

    public Long getId() {
        return id;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public String getInterviewRound() {
        return interviewRound;
    }

    public String getInterviewDate() {
        return interviewDate;
    }

    public String getInterviewType() {
        return interviewType;
    }

    public String getResult() {
        return result;
    }

    public String getNote() {
        return note;
    }

}
