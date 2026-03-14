package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.Service;

public interface ServiceRepository extends JpaRepository<Service,Long> {
}