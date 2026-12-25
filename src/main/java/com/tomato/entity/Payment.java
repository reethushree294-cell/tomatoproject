package com.tomato.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")

public class Payment {
	

	    @Id
	    @GeneratedValue(strategy = "")
	    private Long id;

	    private Long orderId;
	    private Double amount;
	    private String method;

	    @Enumerated(EnumType.STRING)
	    private PaymentStatus status = PaymentStatus.PENDING;

	    private String transactionReference;

	    private LocalDateTime createdAt = LocalDateTime.now();

	    public Payment() {}

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public Long getOrderId() { return orderId; }
	    public void setOrderId(Long orderId) { this.orderId = orderId; }

	    public Double getAmount() { return amount; }
	    public void setAmount(Double amount) { this.amount = amount; }

	    public String getMethod() { return method; }
	    public void setMethod(String method) { this.method = method; }

	    public PaymentStatus getStatus() { return status; }
	    public void setStatus(PaymentStatus status) { this.status = status; }

	    public String getTransactionReference() { return transactionReference; }
	    public void setTransactionReference(String transactionReference) {
	        this.transactionReference = transactionReference;
	    }

	    public LocalDateTime getCreatedAt() { return createdAt; }
	    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

		public void setPaymentStatus(String string) {
			// TODO Auto-generated method stub
			
		}
	}


