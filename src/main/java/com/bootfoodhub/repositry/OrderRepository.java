package com.bootfoodhub.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bootfoodhub.entities.Order;

public interface OrderRepository extends JpaRepository<Order , Integer>{

    

    
}
