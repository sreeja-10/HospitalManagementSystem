package com.hospital.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientName;
    private int amount;
    private String paymentMethod;
    private String status;

    public Payment(){}

    public Long getId() { return id; }

    public String getPatientName() { return patientName; }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getAmount() { return amount; }

    public void setAmount(int amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}