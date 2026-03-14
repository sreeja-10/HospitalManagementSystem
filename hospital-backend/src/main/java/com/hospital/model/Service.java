package com.hospital.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;
    private int price;

    public Service(){}

    public Long getId() { return id; }

    public String getServiceName() { return serviceName; }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public int getPrice() { return price; }

    public void setPrice(int price) { this.price = price; }
}