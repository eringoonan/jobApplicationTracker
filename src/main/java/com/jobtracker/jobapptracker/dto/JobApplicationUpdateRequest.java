package com.jobtracker.jobapptracker.dto;

import java.time.LocalDate;

import com.jobtracker.jobapptracker.model.enums.ApplicationStatus;

public class JobApplicationUpdateRequest {

    private String company;
    private String role;
    private LocalDate dateApplied;
    private String applicationLink;
    private String salary;
    private String location;
    private ApplicationStatus status;
    private String notes;
    
    public String getCompany() {
        return company;
    }
    public void setCompany(String company) {
        this.company = company;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public LocalDate getDateApplied() {
        return dateApplied;
    }
    public void setDateApplied(LocalDate dateApplied) {
        this.dateApplied = dateApplied;
    }
    public String getApplicationLink() {
        return applicationLink;
    }
    public void setApplicationLink(String applicationLink) {
        this.applicationLink = applicationLink;
    }
    public String getSalary() {
        return salary;
    }
    public void setSalary(String salary) {
        this.salary = salary;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public ApplicationStatus getStatus() {
        return status;
    }
    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }

    
}