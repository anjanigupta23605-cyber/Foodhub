package com.bootfoodhub.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bootfoodhub.entities.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer>{

    

    
}
