package com.tomato.service;
import com.tomato.entity.Rider;
import com.tomato.respository.RiderRepository;

import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class RiderService {



    private final RiderRepository riders;

    public RiderService(RiderRepository riders) {
        this.riders = riders;
    }

    public Rider save(Rider rider) {
        return riders.save(rider);
    }

    public List<Rider> findAll() {
        return riders.findAll();
    }

    public Rider updateLocation(
            Long id, Double latitude, Double longitude) {

        Rider rider = riders.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Rider not found"));

        rider.setLatitude(latitude);
        rider.setLongitude(longitude);

        return riders.save(rider);
    }
}



