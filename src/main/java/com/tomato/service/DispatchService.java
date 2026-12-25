package com.tomato.service;
import com.tomato.entity.Order;

import com.tomato.entity.Rider;
import com.tomato.respository.OrderRepository;
import com.tomato.respository.RiderRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;

@Service

public class DispatchService {
	

	
	

	    private final OrderRepository orderRepository;
	    private final RiderRepository riderRepository;

	    public DispatchService(
	            OrderRepository orderRepository,
	            RiderRepository riderRepository) {

	        this.orderRepository = orderRepository;
	        this.riderRepository = riderRepository;
	    }

	    @Transactional
	    public Order assignNearestRider(Long orderId) {

	        Rider order = orderRepository.findById(orderId)
	                .orElseThrow(() ->
	                    new RuntimeException("Order not found"));

	        if (order.getRiderId() != null) {
	            throw new RuntimeException("Order already assigned");
	        }

	        Rider rider = riderRepository.findByAvailableTrue()
	                .stream()
	                .filter(r -> r.getActiveOrders() < r.getCapacity())
	                .min(Comparator.comparingDouble(r ->
	                    calculateDistance(
	                        order.getDeliveryLatitude(),
	                        order.getDeliveryLongitude(),
	                        r.getLatitude(),
	                        r.getLongitude()
	                    )))
	                .orElseThrow(() ->
	                    new RuntimeException("No available rider"));

	        rider.setActiveOrders(rider.getActiveOrders() + 1);

	        if (rider.getActiveOrders() >= rider.getCapacity()) {
	            rider.setAvailable(false);
	        }

	        riderRepository.save(rider);

	        order.setRiderId(rider.getId());
	        order.setStatus(OrderStatus.ASSIGNED);

	        return orderRepository.save(order);
	    }

	    private double calculateDistance(
	            Double lat1, Double lon1,
	            Double lat2, Double lon2) {

	        if (lat1 == null || lon1 == null ||
	            lat2 == null || lon2 == null) {
	            return Double.MAX_VALUE;
	        }

	        double dLat = Math.toRadians(lat2 - lat1);
	        double dLon = Math.toRadians(lon2 - lon1);

	        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
	                + Math.cos(Math.toRadians(lat1))
	                * Math.cos(Math.toRadians(lat2))
	                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

	        return 6371 * 2 * Math.atan2(
	                Math.sqrt(a), Math.sqrt(1 - a));
	    }
	}


