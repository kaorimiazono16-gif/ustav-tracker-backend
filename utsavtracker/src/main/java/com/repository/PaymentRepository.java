package com.repository;

import com.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByDonorId(Long donorId);

    @Query("SELECT SUM(p.amount) FROM Payment p")
    Double getTotalPayments();
}