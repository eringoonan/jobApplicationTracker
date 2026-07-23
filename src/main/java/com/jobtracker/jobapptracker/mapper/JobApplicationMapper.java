package com.jobtracker.jobapptracker.mapper;

import com.jobtracker.jobapptracker.dto.JobApplicationRequest;
import com.jobtracker.jobapptracker.dto.JobApplicationResponse;
import com.jobtracker.jobapptracker.model.JobApplication;

public class JobApplicationMapper {

    public static JobApplication toEntity(JobApplicationRequest request) {

        JobApplication job = new JobApplication();

        job.setCompany(request.getCompany());
        job.setRole(request.getRole());
        job.setApplicationLink(request.getApplicationLink());
        job.setSalary(request.getSalary());
        job.setLocation(request.getLocation());
        job.setStatus(request.getStatus());
        job.setDateApplied(request.getDateApplied());
        job.setNotes(request.getNotes());

        return job;
    }

    public static JobApplicationResponse toResponse(JobApplication job) {

        JobApplicationResponse response = new JobApplicationResponse();

        response.setId(job.getId());
        response.setCompany(job.getCompany());
        response.setRole(job.getRole());
        response.setApplicationLink(job.getApplicationLink());
        response.setSalary(job.getSalary());
        response.setLocation(job.getLocation());
        response.setStatus(job.getStatus());
        response.setDateApplied(job.getDateApplied());
        response.setStatusHistory(
                job.getStatusHistory()
                        .stream()
                        .map(com.jobtracker.jobapptracker.model.StatusHistory::getStatus)
                        .toList()
        );
        response.setNotes(job.getNotes());
        response.setCreatedAt(job.getCreatedAt());
        response.setUpdatedAt(job.getUpdatedAt());

        return response;
    }
}