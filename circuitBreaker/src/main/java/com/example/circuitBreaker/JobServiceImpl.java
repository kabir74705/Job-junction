package com.example.circuitBreaker;

import com.example.circuitBreaker.DTO.JobDto;
import com.example.circuitBreaker.entity.Job;
import com.example.circuitBreaker.external.Company;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;


    int attempt = 0;

    @Autowired
    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    // Create a new Job
    @Override
    public Job createJob(Job job) {
        return jobRepository.save(job);  // Save the Job entity to the database
    }

    // Get a Job by ID
    @Override
    public Optional<Job> getJobById(Long id) {
        return jobRepository.findById(id);  // Retrieve the Job by ID from the database
    }

//    @CircuitBreaker(name="myCircuitBreaker",fallbackMethod = "abc")
    @Retry(name="myRetry")
    @Override
    public List<JobDto> getAllJobs() {
        System.out.println("attempt:::" + ++attempt);
        List<Job> jobs = jobRepository.findAll();
        List<JobDto> jobDtos = new ArrayList<>();
        RestTemplate restTemplate = new RestTemplate();
        for(Job job : jobs){
         JobDto jobDto = new JobDto();
         jobDto.setJob(job);
         Company company = restTemplate.getForObject("http://localhost:8081/api/companies/" + job.getCompanyId(), Company.class);
         jobDto.setCompany(company);
         jobDtos.add(jobDto);
        }
        return jobDtos;
    }
    public List<String> abc(Exception e){
        List<String> l = new ArrayList<>();
        l.add("kabir");
        return l;
    }

    // Update an existing Job
    @Override
    public Job updateJob(Long id, Job job) {
        // Check if the Job exists
        if (!jobRepository.existsById(id)) {
            throw new RuntimeException("Job not found with ID: " + id);
        }

        // Set the ID of the new job to be updated
        job.setId(id);

        return jobRepository.save(job);  // Save the updated Job entity to the database
    }

    // Delete a Job by ID
    @Override
    public void deleteJob(Long id) {
        // Check if the Job exists before deleting
        if (!jobRepository.existsById(id)) {
            throw new RuntimeException("Job not found with ID: " + id);
        }

        jobRepository.deleteById(id);  // Delete the Job from the database
    }
}

