package com.bootfoodhub.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bootfoodhub.entities.Cart;
import java.util.Optional;
public interface CartRepository extends JpaRepository<Cart, Integer>{

    Optional<Cart> findByCustomerId(int customerId);

    
}
