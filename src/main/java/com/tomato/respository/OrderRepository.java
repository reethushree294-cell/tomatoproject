package com.tomato.respository;
import com.tomato.entity.CREATED;
import com.tomato.entity.Order;
import com.tomato.entity.Rider;


import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {






    List<Order> findByStatus(CREATED created);

    List<Order> findByCustomerId(Long customerId);

    List<Order> findByRiderId(Long riderId);

    Optional<Order> findByIdempotencyKey(String idempotencyKey);

	Optional<Rider> findById(Long orderId);

	Order save(Order order);

	List<Order> findAll();

	Order save(Rider order);
}


