package com.tomato.controller;
import com.tomato.entity.Payment;
import com.tomato.service.PaymentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")

public class PaymentController {



    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public Payment create(@RequestBody Payment payment) {
        return service.create(payment);
    }

    @GetMapping("/{orderId}")
    public List<Payment> findByOrder(
            @PathVariable Long orderId) {

        return service.findByOrder(orderId);
    }
}



