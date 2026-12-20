package com.bootfoodhub.repositry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bootfoodhub.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
Optional<Customer> findByEmail(String email);
    

    
}
