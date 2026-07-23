package com.jobtracker.jobapptracker.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.jobtracker.jobapptracker.model.enums.ApplicationStatus;

@Entity
public class StatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private LocalDateTime changedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_application_id")
    private JobApplication jobApplication;

    public StatusHistory() {}

    public StatusHistory(ApplicationStatus status, JobApplication jobApplication) {
        this.status = status;
        this.changedAt = LocalDateTime.now();
        this.jobApplication = jobApplication;
    }

    public Long getId() {
        return id;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public LocalDateTime getChangedAt() {
        return changedAt;
    }

    public JobApplication getJobApplication() {
        return jobApplication;
    }

    
}
