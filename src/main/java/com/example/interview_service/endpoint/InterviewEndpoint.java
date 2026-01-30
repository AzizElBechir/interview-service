package com.example.interview_service.endpoint;

import com.example.interview_service.entity.Interview;
import com.example.interview_service.model.*;
import com.example.interview_service.repository.InterviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;
import java.util.stream.Collectors;

@Endpoint
public class InterviewEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/interview-service";

    @Autowired
    private InterviewRepository interviewRepository;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetInterviewsRequest")
    @ResponsePayload
    public GetInterviewsResponse getInterviews(@RequestPayload GetInterviewsRequest request) {
        GetInterviewsResponse response = new GetInterviewsResponse();
        InterviewList interviewList = new InterviewList();

        List<Interview> entities = interviewRepository.findAll();
        List<com.example.interview_service.model.Interview> interviews = entities.stream()
                .map(this::convertToSoapModel)
                .collect(Collectors.toList());

        interviewList.getInterview().addAll(interviews);
        response.setInterviews(interviewList);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreateInterviewRequest")
    @ResponsePayload
    public CreateInterviewResponse createInterview(@RequestPayload CreateInterviewRequest request) {
        CreateInterviewResponse response = new CreateInterviewResponse();

        Interview entity = new Interview();
        entity.setCandidateId(request.getCandidateId());
        entity.setStatus("SCHEDULED");
        Interview savedEntity = interviewRepository.save(entity);

        response.setInterview(convertToSoapModel(savedEntity));

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "MarkInterviewDoneRequest")
    @ResponsePayload
    public MarkInterviewDoneResponse markInterviewDone(@RequestPayload MarkInterviewDoneRequest request) {
        MarkInterviewDoneResponse response = new MarkInterviewDoneResponse();

        Interview entity = interviewRepository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Interview not found with id: " + request.getId()));

        entity.setStatus("DONE");
        Interview updatedEntity = interviewRepository.save(entity);

        response.setInterview(convertToSoapModel(updatedEntity));

        return response;
    }

    private com.example.interview_service.model.Interview convertToSoapModel(Interview entity) {
        com.example.interview_service.model.Interview interview = new com.example.interview_service.model.Interview();
        interview.setId(entity.getId());
        interview.setCandidateId(entity.getCandidateId());
        interview.setStatus(entity.getStatus());
        return interview;
    }
}
