package com.tomato.service;

import com.tomato.entity.Order;
import com.tomato.entity.Rider;
import com.tomato.respository.OrderRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(Order order) {
        order.setId(null);
        order.setStatus(OrderStatus.CREATED);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Rider getOrderById(Long id) {
        return (Rider) orderRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Order not found"));
    }

    public Order updateStatus(Long id, com.tomato.entity.OrderStatus status) {
        Rider order = (Rider) getOrderById(id);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    public List<Order> getCustomerOrders(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}