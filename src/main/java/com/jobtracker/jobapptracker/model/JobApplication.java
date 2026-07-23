package com.jobtracker.jobapptracker.model;
import com.jobtracker.jobapptracker.model.enums.ApplicationStatus;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


import java.time.LocalDate;
import java.time.LocalDateTime;

// tells JPA the class maps to a database table
@Entity
@Table(name = "job_applications")

public class JobApplication {
    @Id // defines primary key of table
    @GeneratedValue(strategy = GenerationType.IDENTITY) // generate value, don't set manually, auto increment
    private Long id;

    @Column(nullable = false) // this column cannot be null
    private String company;

    @Column(nullable = false) 
    private String role;

    private LocalDate dateApplied;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Column(length = 1000) // allow up to 1000 characters
    private String applicationLink;
    private String salary;
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ApplicationStatus status;

    @OneToMany(mappedBy = "jobApplication", cascade = CascadeType.ALL, orphanRemoval = true) // When I load a JobApplication, Hibernate can fetch all matching StatusHistory rows using job_application_id
    private List<StatusHistory> statusHistory = new ArrayList<>();
    
    private String notes;

    public JobApplication(){
    }

    // constructor
    public JobApplication(
        String company,
        String role,
        LocalDate dateApplied,
        String applicationLink,
        String salary,
        String location,
        ApplicationStatus status,
        List<StatusHistory> statusHistory,
        String notes) {
            this.company = company;
            this.role = role;
            this.dateApplied = dateApplied;
            this.applicationLink = applicationLink;
            this.salary = salary;
            this.location = location;
            this.status = status;
            this.statusHistory = statusHistory;
            this.notes = notes;
        }

    public Long getId() {
        return id;
    }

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

    public void setId(Long id) {
        this.id = id;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDate getDateApplied() {
        return dateApplied;
    }

    public void setDateApplied(LocalDate dateApplied) {
        this.dateApplied = dateApplied;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    

    @PrePersist // run method before entity is first saved to the db
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate // run method before entity is updated
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void updateStatus(ApplicationStatus newStatus) {

        if (newStatus == null || newStatus == this.status) return;

        // save old status into history
        StatusHistory history = new StatusHistory(this.status, this);

        this.statusHistory.add(history);

        this.status = newStatus;
    }

    public List<StatusHistory> getStatusHistory() {
        return statusHistory;
    }

    public void setStatusHistory(List<StatusHistory> statusHistory) {
        this.statusHistory = statusHistory;
    }

    
    
}
