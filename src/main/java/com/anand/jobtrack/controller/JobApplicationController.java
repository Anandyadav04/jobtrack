package com.anand.jobtrack.controller;

import java.util.List;

import com.anand.jobtrack.repository.*;
import com.anand.jobtrack.entity.*;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {
    
    private final JobApplicationRepository repository;

    public JobApplicationController(JobApplicationRepository repository) {
        this.repository = repository;
    }

    //Get all job application
    @GetMapping
    public List<JobApplication> getAllApplications() {
        return repository.findAll();
    }

    //Create job application
    @PostMapping
    public JobApplication createApplication(@RequestBody JobApplication application) {
        return repository.save(application);
    }

}
