
package com.bootfoodhub.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bootfoodhub.entities.Order;
import com.bootfoodhub.services.OrderService;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Create Order
    @PostMapping("/orders")
    public Order createOrder(@RequestBody Order order) {
        return orderService.addOrder(order);
    }

    // Get All Orders
    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    // Get Order By ID
    @GetMapping("/orders/{id}")
    public Order getOrderById(@PathVariable int id) {
        return orderService.getOrderById(id).orElseThrow();
    }

    // Delete Order
    @DeleteMapping("/orders/{id}")
    public void deleteOrder(@PathVariable int id) {
        orderService.deleteOrder(id);
    }

    // Get Orders By Customer ID (Order History)
    @GetMapping("/orders/customer/{customerId}")
    public List<Order> getOrdersByCustomerId(@PathVariable int customerId) {
        return orderService.getOrdersByCustomerId(customerId);
    }

    // Update Order Status
    @PutMapping("/orders/{id}/status")
    public Order updateOrderStatus(
            @PathVariable int id,
            @RequestBody String status) {

        return orderService.updateOrderStatus(id, status);
    }
}
