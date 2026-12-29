
package com.bootfoodhub.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bootfoodhub.entities.Order;
import com.bootfoodhub.repositry.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Create Order
    public Order addOrder(Order order) {
        return orderRepository.save(order);
    }

    // Get All Orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get Order By ID
    public Optional<Order> getOrderById(int id) {
        return orderRepository.findById(id);
    }

    // Delete Order
    public void deleteOrder(int id) {
        orderRepository.deleteById(id);
    }

    // Get Orders By Customer ID
    public List<Order> getOrdersByCustomerId(int customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    // Update Order Status
    public Order updateOrderStatus(int id, String status) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);

        return orderRepository.save(order);
    }
}
