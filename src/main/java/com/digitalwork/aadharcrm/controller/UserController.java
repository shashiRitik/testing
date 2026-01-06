package com.digitalwork.aadharcrm.controller;


import com.digitalwork.aadharcrm.dtos.UserRequestDto;
import com.digitalwork.aadharcrm.dtos.UserResponseDto;
import com.digitalwork.aadharcrm.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {

    private UserService userService;

    @PostMapping("/create")
    public  ResponseEntity<UserResponseDto> createUser(@RequestBody UserRequestDto req) {
        UserResponseDto response = userService.createUser(req);
        return ResponseEntity.ok(response);
    }
}
