package com.jobtracker.jobapptracker.service;

import org.springframework.stereotype.Service;
import com.jobtracker.jobapptracker.model.enums.ApplicationStatus;
import com.jobtracker.jobapptracker.repository.JobApplicationRepository;


import com.jobtracker.jobapptracker.dto.AnalyticsResponse;

@Service
public class AnalyticsService {
    private final JobApplicationRepository repository;

    public AnalyticsService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    // calculate interview rate
    public AnalyticsResponse calculateInterviewRate() {
       long totalApplications = repository.count();
       // handle if no applications
        if (totalApplications == 0) {
            AnalyticsResponse response = new AnalyticsResponse();
            response.setTotalApplications(0);
            response.setInterviewRate(0.0);
            return response;
        }

       long interviews = repository.countApplicationsThatReachedStatus(ApplicationStatus.INTERVIEW);
       double interviewRate = (double) interviews / totalApplications;
       AnalyticsResponse response = new AnalyticsResponse();
       response.setTotalApplications(totalApplications);
       response.setInterviewRate(interviewRate);
       return response;
    }
    // calculate rejection rate
    public AnalyticsResponse calculateRejectionRate() {
        long totalApplications = repository.count();
        long rejections = repository.countApplicationsThatReachedStatus(ApplicationStatus.REJECTED);
        double rejectionRate = (double) rejections / totalApplications;
        AnalyticsResponse response = new AnalyticsResponse();
        response.setTotalApplications(totalApplications);
        response.setRejectionRate(rejectionRate);
        return response;
    }

    // calculate offer rate


    // return applications between two dates

    // rate response
}
