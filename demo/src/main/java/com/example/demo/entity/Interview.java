package com.example.demo.entity;

public class Interview {

    private Long id;
    private Long companyId;
    private String interviewRound;
    private String interviewDate;
    private String interviewType;
    private String result;
    private String note;

    public Interview() {

    }

    public Interview(Long id, Long companyId, String interviewRound, String interviewDate, String interviewType, String result, String note) {
        this.id = id;
        this.companyId = companyId;
        this.interviewRound = interviewRound;
        this.interviewDate = interviewDate;
        this.interviewType = interviewType;
        this.result = result;
        this.note = note;

    }

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public Long getCompanyId(){
        return companyId;
    }

    public void setCompanyId(Long companyId){
        this.companyId = companyId;
    }

    public String getInterviewRound(){
        return interviewRound;
    }

    public void setInterviewRound(String interviewRound){
        this.interviewRound = interviewRound;
    }

    public String getInterviewDate(){
        return interviewDate;
    }

    public void setInterviewDate(String interviewDate){
        this.interviewDate = interviewDate;
    }

    public String getInterviewType(){
        return interviewType;
    }

    public void setInterviewType(String interviewType){
        this.interviewType = interviewType;
    }

    public String getResult(){
        return result;
    }

    public void setResult(String result){
        this.result = result;
    }

    public String getNote(){
        return note;
    }

    public void setNote(String note){
        this.note = note;
    }


}
