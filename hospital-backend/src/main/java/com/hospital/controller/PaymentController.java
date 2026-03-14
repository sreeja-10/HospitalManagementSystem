package com.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.model.Payment;
import com.hospital.repository.PaymentRepository;

@RestController
@RequestMapping("/payment")
@CrossOrigin
public class PaymentController {

    @Autowired
    private PaymentRepository repo;

    @PostMapping
    public Payment makePayment(@RequestBody Payment payment){

        payment.setStatus("SUCCESS");

        return repo.save(payment);
    }
}