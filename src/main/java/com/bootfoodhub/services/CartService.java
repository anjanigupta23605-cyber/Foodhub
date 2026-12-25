package com.bootfoodhub.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bootfoodhub.entities.Cart;
import com.bootfoodhub.repositry.CartRepository;

@Service
public class CartService {
    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }
     public Optional<Cart> getCartById(int id) {
        return cartRepository.findById(id);
    }

    public Cart createCart(Cart cart) {
        return cartRepository.save(cart);
    }

    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    public void deleteCart(int id) {
        cartRepository.deleteById(id);
    }
}
