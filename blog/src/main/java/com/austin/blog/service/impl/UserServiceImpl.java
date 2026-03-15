package com.austin.blog.service.impl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.austin.blog.domain.entity.User;
import com.austin.blog.repository.UserRepository;
import com.austin.blog.service.UserService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    
    @Override
    public User getUserById(UUID id) {
       return userRepository.findById(id)
       .orElseThrow(() -> new EntityNotFoundException("User not found with id " + id));
    }

    
}
