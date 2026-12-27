package com.bootfoodhub.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bootfoodhub.entities.OrderItem;
import com.bootfoodhub.repositry.OrderItemRepository;
//import com.bootfoodhub.repositry.OrderRepository;

@Service
public class OrderItemService {
   // private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    public OrderItemService(OrderItemRepository orderItemRepository) {
    this.orderItemRepository = orderItemRepository;
}

    public OrderItem addOrderItem(OrderItem orderItem){
        return orderItemRepository.save(orderItem);
    }

    public List<OrderItem> getAllOrderItems(){
        return orderItemRepository.findAll();
    }

   public Optional<OrderItem> getOrderItemById(int id) {
    return orderItemRepository.findById(id);
}

    public void deleteOrderItem(int id) {
    orderItemRepository.deleteById(id);
}
}
