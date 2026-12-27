

package com.bootfoodhub.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bootfoodhub.entities.OrderItem;
import com.bootfoodhub.services.OrderItemService;
import java.util.Optional;

@RestController
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    // Create OrderItem
    @PostMapping("/order-items")
    public OrderItem addOrderItem(@RequestBody OrderItem orderItem) {
        return orderItemService.addOrderItem(orderItem);
    }

    // Get all OrderItems
    @GetMapping("/order-items")
    public List<OrderItem> getAllOrderItems() {
        return orderItemService.getAllOrderItems();
    }

    // Get OrderItem by ID
   // @GetMapping("/order-items/{id}")
  //  public OrderItem getOrderItemById(@PathVariable int id) {
     //   return orderItemService.getOrderItemById(id).orElseThrow();
    //}
    @GetMapping("/order-items/{id}")
public OrderItem getOrderItemById(@PathVariable int id) {

    System.out.println("Requested ID: " + id);

    Optional<OrderItem> item = orderItemService.getOrderItemById(id);

    System.out.println("Found: " + item.isPresent());

    return item.orElseThrow();
}

    // Delete OrderItem
    @DeleteMapping("/order-items/{id}")
    public void deleteOrderItem(@PathVariable int id) {
        orderItemService.deleteOrderItem(id);
    }
}
