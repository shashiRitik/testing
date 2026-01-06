package com.digitalwork.aadharcrm.mapper;

import com.digitalwork.aadharcrm.dtos.CreateSubUserDto;
import com.digitalwork.aadharcrm.dtos.SubUserResponseDto;
import com.digitalwork.aadharcrm.entities.SubUser;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubUserMapper {
    SubUserResponseDto toDto(SubUser subUser);
    SubUser toRequest(CreateSubUserDto dto);
}
