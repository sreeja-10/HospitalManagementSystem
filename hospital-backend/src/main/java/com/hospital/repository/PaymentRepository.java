package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
}