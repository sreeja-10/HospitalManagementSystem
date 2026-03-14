package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.model.Service;
import com.hospital.repository.ServiceRepository;

@RestController
@RequestMapping("/services")
@CrossOrigin
public class ServiceController {

    @Autowired
    private ServiceRepository repo;

    @GetMapping
    public List<Service> getServices(){
        return repo.findAll();
    }

    @PostMapping
    public Service addService(@RequestBody Service service){
        return repo.save(service);
    }
}
