
package com.bootfoodhub.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bootfoodhub.entities.Cart;
import com.bootfoodhub.entities.CartItem;
import com.bootfoodhub.entities.Order;
import com.bootfoodhub.entities.OrderItem;

import com.bootfoodhub.repositry.CartItemRepository;
import com.bootfoodhub.repositry.CartRepository;
import com.bootfoodhub.repositry.OrderItemRepository;
import com.bootfoodhub.repositry.OrderRepository;

@Service
public class CheckoutService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public CheckoutService(
            CartRepository cartRepository,
            CartItemRepository cartItemRepository,
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository) {

        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Transactional
    public Order checkout(int customerId) {

        // Find customer's cart
        Cart cart = cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        // Find all items in cart
        List<CartItem> cartItems =
                cartItemRepository.findByCartId(cart.getId());

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // Calculate total amount
        double totalAmount = 0;

        for (CartItem item : cartItems) {
            totalAmount += item.getFood().getPrice()
                    * item.getQuantity();
        }

        // Create new Order
        Order order = new Order();

        order.setCustomer(cart.getCustomer());
        order.setOrderdate(LocalDateTime.now());
        order.setTotalAmount(totalAmount);
        order.setStatus("PLACED");

        Order savedOrder = orderRepository.save(order);

        // Create OrderItems
        for (CartItem item : cartItems) {

            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(savedOrder);
            orderItem.setFood(item.getFood());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(item.getFood().getPrice());

            orderItemRepository.save(orderItem);
        }

        // Clear customer's cart
        cartItemRepository.deleteAll(cartItems);

        // Return saved Order
        return savedOrder;
    }
}
