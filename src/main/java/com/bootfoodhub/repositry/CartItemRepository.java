package com.bootfoodhub.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bootfoodhub.entities.CartItem;
import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Integer>{

    List<CartItem> findByCartId(int cartId);
    

}
