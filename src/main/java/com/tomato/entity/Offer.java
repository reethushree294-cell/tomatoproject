package com.tomato.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "offers")

public class Offer {
	
	    @Id
	    @GeneratedValue(strategy = "")
	    private Long id;

	    private String code;
	    private String description;
	    private Double discountPercent;
	    private boolean active = true;
	    private LocalDateTime validUntil;

	    public Offer() {}

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getCode() { return code; }
	    public void setCode(String code) { this.code = code; }

	    public String getDescription() { return description; }
	    public void setDescription(String description) { this.description = description; }

	    public Double getDiscountPercent() { return discountPercent; }
	    public void setDiscountPercent(Double discountPercent) {
	        this.discountPercent = discountPercent;
	    }

	    public boolean isActive() { return active; }
	    public void setActive(boolean active) { this.active = active; }

	    public LocalDateTime getValidUntil() { return validUntil; }
	    public void setValidUntil(LocalDateTime validUntil) {
	        this.validUntil = validUntil;
	    }

		public Object getRiderId() {
			// TODO Auto-generated method stub
			return null;
		}

		public Object getStatus() {
			// TODO Auto-generated method stub
			return null;
		}

		public void setStatus(String string) {
			// TODO Auto-generated method stub
			
		}
	}


