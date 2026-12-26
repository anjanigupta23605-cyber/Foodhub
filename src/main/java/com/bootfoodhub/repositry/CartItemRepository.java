package com.bootfoodhub.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bootfoodhub.entities.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Integer>{

    

}
