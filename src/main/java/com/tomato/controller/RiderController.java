package com.tomato.controller;
import com.tomato.entity.Rider;
import com.tomato.respository.OfferRepository;
import com.tomato.entity.Offer;


import com.tomato.service.RiderService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/riders")

public class RiderController {



    private final RiderService service;
    private final OfferRepository offers;

    public RiderController(
            RiderService service,
            OfferRepository offers) {

        this.service = service;
        this.offers = offers;
    }

    @PostMapping
    public Rider create(@RequestBody Rider rider) {
        return service.save(rider);
    }

    @GetMapping
    public List<Rider> findAll() {
        return service.findAll();
    }

    @PostMapping("/{id}/location")
    public Rider updateLocation(
            @PathVariable Long id,
            @RequestParam Double latitude,
            @RequestParam Double longitude) {

        return service.updateLocation(
            id, latitude, longitude
        );
    }

    @PostMapping("/{id}/offers/{offerId}/accept")
    public Offer acceptOffer(
            @PathVariable Long id,
            @PathVariable Long offerId) {

        Offer offer = offers.findById(offerId)
            .orElseThrow(() ->
                new RuntimeException("Offer not found"));

        if (!offer.getRiderId().equals(id)) {
            throw new RuntimeException(
                "Offer does not belong to this rider");
        }

        if (!"PENDING".equals(offer.getStatus())) {
            throw new RuntimeException(
                "Offer is no longer available");
        }

        offer.setStatus("ACCEPTED");

        return offers.save(offer);
    }
}



