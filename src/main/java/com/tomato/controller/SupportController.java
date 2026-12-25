package com.tomato.controller;
import com.tomato.service.SupportService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/support")

public class SupportController {



    private final SupportService service;

    public SupportController(SupportService service) {
        this.service = service;
    }

    @GetMapping("/{orderId}")
    public String support(
            @PathVariable Long orderId) {

        return service.getSupportMessage(orderId);
    }
}



