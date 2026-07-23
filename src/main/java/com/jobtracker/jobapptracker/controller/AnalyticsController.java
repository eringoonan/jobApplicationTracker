package com.jobtracker.jobapptracker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobtracker.jobapptracker.dto.AnalyticsResponse;
import com.jobtracker.jobapptracker.service.AnalyticsService;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {
    private final AnalyticsService service;

    public AnalyticsController(AnalyticsService service) {
        this.service = service;
    }

    @GetMapping("/interviewRate")
    public ResponseEntity<AnalyticsResponse> interviewRate() {
        return ResponseEntity.ok(service.calculateInterviewRate());
    }

    @GetMapping("/rejectionRate")
    public ResponseEntity<AnalyticsResponse> rejectionRate() {
        return ResponseEntity.ok(service.calculateRejectionRate());
    }
}
