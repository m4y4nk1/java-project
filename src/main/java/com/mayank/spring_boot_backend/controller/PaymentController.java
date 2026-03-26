package com.mayank.spring_boot_backend.controller;

import com.mayank.spring_boot_backend.dto.PaymentDto;
import com.mayank.spring_boot_backend.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/process")
    public ResponseEntity<PaymentDto> processPayment(@RequestBody Map<String, Object> payload) {
        Long ticketId = Long.valueOf(payload.get("ticketId").toString());
        Double amount = Double.valueOf(payload.get("amount").toString());
        
        PaymentDto paymentDto = paymentService.processPayment(ticketId, amount);
        return new ResponseEntity<>(paymentDto, HttpStatus.CREATED);
    }

    @GetMapping("/ticket/{ticketId}")
    public ResponseEntity<PaymentDto> getPaymentByTicketId(@PathVariable Long ticketId) {
        PaymentDto paymentDto = paymentService.getPaymentByTicketId(ticketId);
        return ResponseEntity.ok(paymentDto);
    }
}
