package com.example.helloworld.service;

import com.example.helloworld.models.User;
import com.example.helloworld.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.ClientInfoStatus;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository UserRepository;


    public User createUser(User User) {
        return UserRepository.save(User);
    }

    public User getUserByID(Long id) {
        return UserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User Not Found"));
    }


    }
