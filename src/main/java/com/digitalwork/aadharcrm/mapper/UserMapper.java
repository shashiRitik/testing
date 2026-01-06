package com.digitalwork.aadharcrm.mapper;

import com.digitalwork.aadharcrm.dtos.UserRequestDto;
import com.digitalwork.aadharcrm.dtos.UserResponseDto;
import com.digitalwork.aadharcrm.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toRequest(UserRequestDto req);
    UserResponseDto  toDto(User user);

}
