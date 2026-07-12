package com.example.demo.DTO;


/*
    DTO is accepte data from Frontend
 */
public class InterviewCreateResponse {

    private Long companyId;
    private String interviewRound;
    private String interviewDate;
    private String interviewType;
    private String note;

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

    public String getNote() {
        return note;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public void setInterviewRound(String interviewRound) {
        this.interviewRound = interviewRound;
    }

    public void setInterviewDate(String interviewDate) {
        this.interviewDate = interviewDate;
    }

    public void setInterviewType(String interviewType) {
        this.interviewType = interviewType;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
