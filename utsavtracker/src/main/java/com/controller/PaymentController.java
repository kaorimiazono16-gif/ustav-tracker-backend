package com.controller;

import com.entity.Payment;
import com.service.UtsavService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private UtsavService utsavService;

    // GET all payments
    @GetMapping
    public List<Payment> getAllPayments() {
        return utsavService.getAllPayments();
    }

    // GET payment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        return utsavService.getPaymentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET payments by donor
    @GetMapping("/donor/{donorId}")
    public List<Payment> getPaymentsByDonor(@PathVariable Long donorId) {
        return utsavService.getPaymentsByDonor(donorId);
    }

    // GET total payments
    @GetMapping("/total")
    public Map<String, Double> getTotalPayments() {
        return Map.of("total", utsavService.getTotalPayments());
    }

    // POST create payment linked to a donor
    @PostMapping("/donor/{donorId}")
    public Payment createPayment(@PathVariable Long donorId, @RequestBody Payment payment) {
        return utsavService.savePayment(donorId, payment);
    }

    // PUT update payment
    @PutMapping("/{id}")
    public ResponseEntity<Payment> updatePayment(@PathVariable Long id, @RequestBody Payment payment) {
        try {
            return ResponseEntity.ok(utsavService.updatePayment(id, payment));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE payment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        utsavService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }
}