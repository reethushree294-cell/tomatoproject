package com.tomato.service;
import com.tomato.entity.Payment;
import com.tomato.respository.PaymentRepository;

import org.springframework.stereotype.Service;
import java.util.List;
@Service

public class PaymentService {








    private final PaymentRepository payments;

    public PaymentService(PaymentRepository payments) {
        this.payments = payments;
    }

    public Payment create(Payment payment) {

        payment.setPaymentStatus("PENDING");

        return payments.save(payment);
    }

    public List<Payment> findByOrder(Long orderId) {
        return payments.findByOrderId(orderId);
    }
}


