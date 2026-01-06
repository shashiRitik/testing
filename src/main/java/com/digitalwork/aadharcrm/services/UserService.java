package com.digitalwork.aadharcrm.services;

import com.digitalwork.aadharcrm.dtos.UserRequestDto;
import com.digitalwork.aadharcrm.dtos.UserResponseDto;
import com.digitalwork.aadharcrm.entities.User;
import com.digitalwork.aadharcrm.mapper.UserMapper;

import com.digitalwork.aadharcrm.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class UserService {


    private final UserMapper userMapper;
    private final UserRepository userRepo;

    public UserResponseDto createUser(UserRequestDto req) {

        // Convert DTO → Entity
        User user = userMapper.toRequest(req);
        User savedUser = userRepo.save(user);

        // Return response DTO
        return userMapper.toDto(savedUser);
    }
}

