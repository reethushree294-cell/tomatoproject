package com.tomato.worker;

import com.tomato.entity.Order;
import com.tomato.entity.OrderStatus;
import com.tomato.respository.OrderRepository;
import com.tomato.service.DispatchService;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component

public class DispatchWorker {

	

	    private final OrderRepository orderRepository;
	    private final DispatchService dispatchService;

	    public DispatchWorker(
	            OrderRepository orderRepository,
	            DispatchService dispatchService) {

	        this.orderRepository = orderRepository;
	        this.dispatchService = dispatchService;
	    }

	    @Scheduled(fixedDelay = 5000)
	    public void dispatchReadyOrders() {

	        try {
				for (Order order :
				        orderRepository.findByStatus(
				                OrderStatus.getREADY_FOR_PICKUP())) {

				    try {
				        dispatchService.assignNearestRider(order.getId());
				    } catch (RuntimeException e) {
				        System.out.println(
				                "Dispatch retry for order " + order.getId()
				                + ": " + e.getMessage());
				    }
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }
	}

