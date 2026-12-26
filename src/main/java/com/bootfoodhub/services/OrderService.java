package com.bootfoodhub.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bootfoodhub.entities.Order;
import com.bootfoodhub.repositry.OrderRepository;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    public OrderService (OrderRepository orderRepository){
        this.orderRepository=orderRepository;
    }

    public Order addOrder(Order order){
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

      public Optional<Order> getOrderById(int id) {
        return orderRepository.findById(id);
    }

    public void deleteOrder(int id){
      orderRepository.deleteById(id);
    }
}
