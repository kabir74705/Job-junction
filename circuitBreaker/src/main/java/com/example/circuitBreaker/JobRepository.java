package com.example.circuitBreaker;

import com.example.circuitBreaker.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
    // You can add custom queries here if needed
}
