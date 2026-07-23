package com.jobtracker.jobapptracker.repository;

import com.jobtracker.jobapptracker.model.JobApplication;
import com.jobtracker.jobapptracker.model.enums.ApplicationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    // paginated
    Page<JobApplication> findAll(Pageable pageable);
    Page<JobApplication> findByStatus(ApplicationStatus status, Pageable pageable);
    Page<JobApplication> findByCompany(String company, Pageable pageable);
    Page<JobApplication> findByLocation(String location, Pageable pageable);

    // unpaginated 
    List<JobApplication> findByStatus(ApplicationStatus status);
    List<JobApplication> findByCompany(String company);
    List<JobApplication> findByRole(String role);
    List<JobApplication> findTop10ByOrderByCreatedAtDesc();
    List<JobApplication> findByStatusOrderByCreatedAtDesc(ApplicationStatus status);
    List<JobApplication> findByLocation(String location);

    long countByStatus(ApplicationStatus status);

    @Query("""
        SELECT COUNT(DISTINCT j.id)
        FROM JobApplication j
        LEFT JOIN j.statusHistory sh
        WHERE j.status = :status
        OR sh.status = :status
    """)
    long countApplicationsThatReachedStatus(@Param("status") ApplicationStatus status);

    long countByDateAppliedBetween(LocalDate dayStart, LocalDate dayEnd);
}