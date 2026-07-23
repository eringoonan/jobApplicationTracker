package com.jobtracker.jobapptracker.controller;

import com.jobtracker.jobapptracker.dto.PagedResponse;
import com.jobtracker.jobapptracker.model.enums.ApplicationStatus;
import com.jobtracker.jobapptracker.service.JobApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jobtracker.jobapptracker.dto.JobApplicationRequest;
import com.jobtracker.jobapptracker.dto.JobApplicationResponse;
import com.jobtracker.jobapptracker.dto.JobApplicationUpdateRequest;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<JobApplicationResponse> create(
            @Valid @RequestBody JobApplicationRequest request) {
        return ResponseEntity.ok(service.create(request));
    }

    @GetMapping
    public ResponseEntity<PagedResponse<JobApplicationResponse>> getAll(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sortBy", defaultValue = "createdAt") String sortBy) {
        return ResponseEntity.ok(service.getAllPaged(page, size, sortBy));
    }


    @GetMapping("/{id}")
    public ResponseEntity<JobApplicationResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobApplicationResponse> update(
            @PathVariable Long id,
            @RequestBody JobApplicationUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<PagedResponse<JobApplicationResponse>> getByStatus(
            @PathVariable ApplicationStatus status,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getByStatusPaged(status, page, size));
    }

    
    @GetMapping("/company/{company}")
    public ResponseEntity<PagedResponse<JobApplicationResponse>> getByCompany(
            @PathVariable String company,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getByCompanyPaged(company, page, size));
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<PagedResponse<JobApplicationResponse>> getByLocation(
            @PathVariable String location,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getByLocationPaged(location, page, size));
    }

    @GetMapping("/latest")
    public ResponseEntity<List<JobApplicationResponse>> getLatest() {
        return ResponseEntity.ok(service.getLatest());
    }
}