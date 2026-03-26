package com.mayank.spring_boot_backend.dto;

import java.time.LocalDateTime;

public class PaymentDto {
    private Long id;
    private Long ticketId;
    private Double amount;
    private String status;
    private LocalDateTime paymentTime;
    private String transactionId;

    public PaymentDto() {}

    public PaymentDto(Long id, Long ticketId, Double amount, String status, LocalDateTime paymentTime, String transactionId) {
        this.id = id;
        this.ticketId = ticketId;
        this.amount = amount;
        this.status = status;
        this.paymentTime = paymentTime;
        this.transactionId = transactionId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTicketId() { return ticketId; }
    public void setTicketId(Long ticketId) { this.ticketId = ticketId; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getPaymentTime() { return paymentTime; }
    public void setPaymentTime(LocalDateTime paymentTime) { this.paymentTime = paymentTime; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
}
