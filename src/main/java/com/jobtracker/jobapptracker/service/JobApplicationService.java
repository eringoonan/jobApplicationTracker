package com.jobtracker.jobapptracker.service;

import com.jobtracker.jobapptracker.dto.PagedResponse;
import com.jobtracker.jobapptracker.model.JobApplication;
import com.jobtracker.jobapptracker.model.enums.ApplicationStatus;
import com.jobtracker.jobapptracker.repository.JobApplicationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.jobtracker.jobapptracker.dto.JobApplicationRequest;
import com.jobtracker.jobapptracker.dto.JobApplicationResponse;
import com.jobtracker.jobapptracker.dto.JobApplicationUpdateRequest;
import com.jobtracker.jobapptracker.exception.JobApplicationNotFoundException;
import com.jobtracker.jobapptracker.mapper.JobApplicationMapper;

import java.util.List;
import java.util.Set;

@Service
public class JobApplicationService {

    private static final Set<String> SORT_FIELDS =
            Set.of("createdAt", "company", "dateApplied", "role");

    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    // create
    public JobApplicationResponse create(JobApplicationRequest request) {
        JobApplication jobApplication = JobApplicationMapper.toEntity(request);
        JobApplication savedJob = repository.save(jobApplication);
        return JobApplicationMapper.toResponse(savedJob);
    }

    // read all (unpaginated)
    public List<JobApplicationResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(JobApplicationMapper::toResponse)
                .toList();
    }

    // read all paginated
    public PagedResponse<JobApplicationResponse> getAllPaged(int page, int size, String sortBy) {
        if (!SORT_FIELDS.contains(sortBy)) sortBy = "createdAt";
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        Page<JobApplication> result = repository.findAll(pageable);
        return toPagedResponse(result);
    }

    // read by id
    public JobApplicationResponse getById(Long id) {
        return repository.findById(id)
                .map(JobApplicationMapper::toResponse)
                .orElseThrow(() ->
                        new JobApplicationNotFoundException("Job application with id " + id + " not found"));
    }

    // delete
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new JobApplicationNotFoundException("Job application with id " + id + " not found");
        }
        repository.deleteById(id);
    }

    // update
    public JobApplicationResponse update(Long id, JobApplicationUpdateRequest request) {
        JobApplication application = repository.findById(id)
                .orElseThrow(() -> new JobApplicationNotFoundException("Job application not found: " + id));

        if (request.getCompany() != null) application.setCompany(request.getCompany());
        if (request.getRole() != null) application.setRole(request.getRole());
        if (request.getDateApplied() != null) application.setDateApplied(request.getDateApplied());
        if (request.getApplicationLink() != null) application.setApplicationLink(request.getApplicationLink());
        if (request.getSalary() != null) application.setSalary(request.getSalary());
        if (request.getLocation() != null) application.setLocation(request.getLocation());
        if (request.getStatus() != null) application.updateStatus(request.getStatus());
        if (request.getNotes() != null) application.setNotes(request.getNotes());

        repository.save(application);
        return JobApplicationMapper.toResponse(application);
    }

    // get by status paginated
    public PagedResponse<JobApplicationResponse> getByStatusPaged(ApplicationStatus status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<JobApplication> result = repository.findByStatus(status, pageable);
        return toPagedResponse(result);
    }

    // get by company paginated
    public PagedResponse<JobApplicationResponse> getByCompanyPaged(String company, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<JobApplication> result = repository.findByCompany(company, pageable);
        return toPagedResponse(result);
    }

    // get by location paginated
    public PagedResponse<JobApplicationResponse> getByLocationPaged(String location, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<JobApplication> result = repository.findByLocation(location, pageable);
        return toPagedResponse(result);
    }

    // unpaginated query methods
    public List<JobApplicationResponse> getByStatus(ApplicationStatus status) {
        return repository.findByStatus(status).stream().map(JobApplicationMapper::toResponse).toList();
    }

    public List<JobApplicationResponse> getByCompany(String company) {
        return repository.findByCompany(company).stream().map(JobApplicationMapper::toResponse).toList();
    }

    public List<JobApplicationResponse> getLatest() {
        return repository.findTop10ByOrderByCreatedAtDesc().stream().map(JobApplicationMapper::toResponse).toList();
    }

    public List<JobApplicationResponse> getByStatusSorted(ApplicationStatus status) {
        return repository.findByStatusOrderByCreatedAtDesc(status).stream().map(JobApplicationMapper::toResponse).toList();
    }

    public List<JobApplicationResponse> getByLocation(String location) {
        return repository.findByLocation(location).stream().map(JobApplicationMapper::toResponse).toList();
    }

    // shared helper
    private PagedResponse<JobApplicationResponse> toPagedResponse(Page<JobApplication> result) {
        List<JobApplicationResponse> content = result.getContent()
                .stream()
                .map(JobApplicationMapper::toResponse)
                .toList();
        return new PagedResponse<>(
                content,
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.isLast()
        );
    }
}