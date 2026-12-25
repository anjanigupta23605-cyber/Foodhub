package com.bootfoodhub.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bootfoodhub.entities.Cart;
import com.bootfoodhub.services.CartService;

@RestController
public class CartController {
    private final CartService cartService;
   public CartController(CartService cartService) {
    this.cartService = cartService;
}
@PostMapping("/carts")
public Cart createCart(@RequestBody Cart cart) {
    return cartService.createCart(cart);
}
@GetMapping("/carts")
public List<Cart> getAllCarts() {
    return cartService.getAllCarts();
}
@GetMapping("/carts/{id}")
public Cart getCartById(@PathVariable int id) {
    return cartService.getCartById(id).orElseThrow();
}
@DeleteMapping("/carts/{id}")
public void deleteCart(@PathVariable int id) {
    cartService.deleteCart(id);
}
}
