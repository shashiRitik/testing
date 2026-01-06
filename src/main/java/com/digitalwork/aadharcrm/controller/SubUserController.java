package com.digitalwork.aadharcrm.controller;


import com.digitalwork.aadharcrm.dtos.CreateSubUserDto;
import com.digitalwork.aadharcrm.dtos.SubUserResponseDto;
import com.digitalwork.aadharcrm.services.SubUserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/subuser")
public class SubUserController {

   private SubUserService subUserService;

    @PostMapping("/create")
    public ResponseEntity<?> createSubUser(@RequestBody CreateSubUserDto dto) {

        // In real project, retailerId should come from JWT token
        var subUser = subUserService.createSubUser(dto);
        return ResponseEntity.ok(subUser);
    }
}

