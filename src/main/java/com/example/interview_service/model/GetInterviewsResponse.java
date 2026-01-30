package com.example.interview_service.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "interviews"
})
@XmlRootElement(name = "GetInterviewsResponse", namespace = "http://example.com/interview-service")
public class GetInterviewsResponse {

    @XmlElement(required = true)
    private InterviewList interviews;

    public InterviewList getInterviews() {
        return interviews;
    }

    public void setInterviews(InterviewList interviews) {
        this.interviews = interviews;
    }
}
