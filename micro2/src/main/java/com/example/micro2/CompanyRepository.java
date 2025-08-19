package com.example.micro2;

import com.example.micro2.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    // JpaRepository provides built-in methods like save(), findById(), findAll(), deleteById(), etc.
}
