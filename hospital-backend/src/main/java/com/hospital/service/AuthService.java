package com.hospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.model.User;
import com.hospital.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    public User register(User user){
        return repo.save(user);
    }

    public boolean login(String email,String password){

        User user = repo.findByEmail(email);

        if(user!=null && user.getPassword().equals(password)){
            return true;
        }

        return false;
    }
}