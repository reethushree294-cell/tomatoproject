package com.tomato.respository;
import com.tomato.entity.Offer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OfferRepository   extends JpaRepository<Offer, Long>{





    List<Offer> findByOrderId(Long orderId);

    List<Offer> findByRiderId(Long riderId);
}



