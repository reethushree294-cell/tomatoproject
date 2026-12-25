package com.tomato.entity;
import java.time.LocalDateTime;
@Entity
@Table(name = "orders")

public class Order {
	

	    @Id
	   
	    private Long id;

	    private Long customerId;
	    private Long restaurantId;
	    private Long riderId;

	    private String deliveryAddress;

	    private Double deliveryLatitude;
	    private Double deliveryLongitude;

	    private Double totalAmount;

//	    @Enumerated(EnumType.STRING)
//	    private OrderStatus status = OrderStatus.CREATED;

	    private LocalDateTime createdAt = LocalDateTime.now();

	    public Order() {}

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public Long getCustomerId() { return customerId; }
	    public void setCustomerId(Long customerId) { this.customerId = customerId; }

	    public Long getRestaurantId() { return restaurantId; }
	    public void setRestaurantId(Long restaurantId) { this.restaurantId = restaurantId; }

	    public Long getRiderId() { return riderId; }
	    public void setRiderId(Long riderId) { this.riderId = riderId; }

	    public String getDeliveryAddress() { return deliveryAddress; }
	    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }

	    public Double getDeliveryLatitude() { return deliveryLatitude; }
	    public void setDeliveryLatitude(Double deliveryLatitude) { this.deliveryLatitude = deliveryLatitude; }

	    public Double getDeliveryLongitude() { return deliveryLongitude; }
	    public void setDeliveryLongitude(Double deliveryLongitude) { this.deliveryLongitude = deliveryLongitude; }

	    public Double getTotalAmount() { return totalAmount; }
	    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

//	    public OrderStatus getStatus() { return status; }
//	    public void setStatus(OrderStatus status) { this.status = status; }

	    public LocalDateTime getCreatedAt() { return createdAt; }
	    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

		public void setStatus(Object cREATED) {
			// TODO Auto-generated method stub
			
		}
	}


