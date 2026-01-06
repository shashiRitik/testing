package com.digitalwork.aadharcrm.dtos;

import lombok.Data;

@Data
public class UserRequestDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String username;
    private String password;
    private String role;
    private Long parentId;
    private Integer coins;
}
