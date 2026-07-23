package com.jobtracker.jobapptracker.dto;

import com.jobtracker.jobapptracker.model.enums.ApplicationStatus;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class JobApplicationRequest {

    @NotBlank
    private String company;

    @NotBlank
    private String role;

    @NotNull
    private LocalDate dateApplied;

    private String applicationLink;
    private String salary;
    private String location;

    @NotNull
    private ApplicationStatus status;

    private String notes;

    public String getCompany() {
        return company;
    }

    public String getRole() {
        return role;
    }

    public String getApplicationLink() {
        return applicationLink;
    }

    public String getSalary() {
        return salary;
    }

    public String getLocation() {
        return location;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDate getDateApplied() {
        return dateApplied;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setApplicationLink(String applicationLink) {
        this.applicationLink = applicationLink;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setDateApplied(LocalDate dateApplied) {
        this.dateApplied = dateApplied;
    }
}