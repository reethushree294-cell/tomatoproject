package com.tomato.respository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tomato.entity.Payment;

import java.util.List;

public interface PaymentRepository  extends JpaRepository<Payment, Long> {

	

	

	    List<Payment> findByOrderId(Long orderId);
	}

