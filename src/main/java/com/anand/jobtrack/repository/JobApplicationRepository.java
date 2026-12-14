package com.anand.jobtrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anand.jobtrack.entity.JobApplication;

public interface JobApplicationRepository 
    extends JpaRepository<JobApplication, Long> {
        
}
