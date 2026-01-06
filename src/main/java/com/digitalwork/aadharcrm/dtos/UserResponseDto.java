package com.digitalwork.aadharcrm.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserResponseDto {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String username;
    private String role;
    private Long parentId;
    private Integer coins;
}
