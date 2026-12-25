package com.tomato.entity;

import com.tomato.service.OrderStatus;

@Entity
@Table(name = "riders")

public class Rider {
	

	    @Id
	    
	    private Long id;

	    private String name;
	    private String phone;

	    private Double latitude;
	    private Double longitude;

	    private boolean available = true;

	    private Integer capacity = 1;
	    private Integer activeOrders = 0;

	    public Rider() {}

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getPhone() { return phone; }
	    public void setPhone(String phone) { this.phone = phone; }

	    public Double getLatitude() { return latitude; }
	    public void setLatitude(Double latitude) { this.latitude = latitude; }

	    public Double getLongitude() { return longitude; }
	    public void setLongitude(Double longitude) { this.longitude = longitude; }

	    public boolean isAvailable() { return available; }
	    public void setAvailable(boolean available) { this.available = available; }

	    public Integer getCapacity() { return capacity; }
	    public void setCapacity(Integer capacity) { this.capacity = capacity; }

	    public Integer getActiveOrders() { return activeOrders; }
	    public void setActiveOrders(Integer activeOrders) { this.activeOrders = activeOrders; }

		public void setStatus(OrderStatus status) {
			// TODO Auto-generated method stub
			
		}

		public Object getRiderId() {
			// TODO Auto-generated method stub
			return null;
		}

		public void setRiderId(Long id2) {
			// TODO Auto-generated method stub
			
		}

		public Double getDeliveryLatitude() {
			// TODO Auto-generated method stub
			return null;
		}

		public Double getDeliveryLongitude() {
			// TODO Auto-generated method stub
			return null;
		}

		public void setStatus(com.tomato.entity.OrderStatus status) {
			// TODO Auto-generated method stub
			
		}
	}


