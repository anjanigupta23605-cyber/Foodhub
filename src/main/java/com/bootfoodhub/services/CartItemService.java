package com.bootfoodhub.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bootfoodhub.entities.CartItem;
import com.bootfoodhub.repositry.CartItemRepository;

@Service
public class CartItemService {
    private final CartItemRepository cartItemRepository;
     public CartItemService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }
    public CartItem addCartItem(CartItem cartItem){
        return cartItemRepository.save(cartItem);
    }
    public List<CartItem> getAllCartItems(){
        return cartItemRepository.findAll();
    }
         public Optional<CartItem> getCartItemById(int id) {
        return cartItemRepository.findById(id);
    }
    

    public void deleteCartItem(int id){
         cartItemRepository.deleteById(id);
    }
    
    
}
