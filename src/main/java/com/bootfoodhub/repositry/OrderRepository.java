package com.bootfoodhub.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bootfoodhub.entities.Order;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order , Integer>{

    List<Order> findByCustomerId(int customerId);

    
}
