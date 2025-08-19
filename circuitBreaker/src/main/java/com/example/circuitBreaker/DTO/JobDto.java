package com.example.circuitBreaker.DTO;
import com.example.circuitBreaker.entity.Job;
import com.example.circuitBreaker.external.Company;

public class JobDto {
private Job job;
private Company company;

    public JobDto() {
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Job getJob() {
        return job;
    }

    public Company getCompany() {
        return company;
    }
}
