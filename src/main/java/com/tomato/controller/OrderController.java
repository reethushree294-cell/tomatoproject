package com.tomato.controller;
import com.tomato.entity.Order;
import com.tomato.entity.OrderStatus;
import com.tomato.entity.Rider;
import com.tomato.service.OrderService;
import com.tomato.service.DispatchService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")

public class OrderController {
	
	    private final OrderService orderService;
	    private final DispatchService dispatchService;

	    public OrderController(
	            OrderService orderService,
	            DispatchService dispatchService) {

	        this.orderService = orderService;
	        this.dispatchService = dispatchService;
	    }

	    @PostMapping
	    public Order createOrder(@RequestBody Order order) {
	        return orderService.createOrder(order);
	    }

	    @GetMapping
	    public List<Order> getAllOrders() {
	        return orderService.getAllOrders();
	    }

	    @GetMapping("/{id}")
	    public Rider getOrder(@PathVariable Long id) {
	        return orderService.getOrderById(id);
	    }

	    @PatchMapping("/{id}/status")
	    public Order updateStatus(
	            @PathVariable Long id,
	            @RequestParam OrderStatus status) {

	        return orderService.updateStatus(id, status);
	    }

	    @PostMapping("/{id}/dispatch")
	    public Order dispatch(@PathVariable Long id) {
	        return dispatchService.assignNearestRider(id);
	    }
	}


