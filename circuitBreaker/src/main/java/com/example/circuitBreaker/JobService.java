package com.example.circuitBreaker;

import com.example.circuitBreaker.DTO.JobDto;
import com.example.circuitBreaker.entity.Job;

import java.util.List;
import java.util.Optional;

public interface JobService {

    // Create a new Job
    Job createJob(Job job);

    // Get a Job by ID
    Optional<Job> getJobById(Long id);

    // Get all Jobs
    List<JobDto> getAllJobs();

    // Update an existing Job
    Job updateJob(Long id, Job job);

    // Delete a Job by ID
    void deleteJob(Long id);
}

