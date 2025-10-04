package com.project.Blog.Service.impl;

import com.project.Blog.Models.User;
import com.project.Blog.Repository.UserRepository;
import com.project.Blog.Service.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public User getUserById(UUID id) {
      return  userRepository.findById(id).
        orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id ));
    }
}
