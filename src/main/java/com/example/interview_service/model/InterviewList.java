package com.example.interview_service.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InterviewList", propOrder = {
    "interview"
})
public class InterviewList {

    @XmlElement(nillable = true)
    protected List<Interview> interview;

    public List<Interview> getInterview() {
        if (interview == null) {
            interview = new ArrayList<>();
        }
        return this.interview;
    }
}
