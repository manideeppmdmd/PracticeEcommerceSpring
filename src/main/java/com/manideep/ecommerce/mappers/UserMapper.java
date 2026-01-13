package com.manideep.ecommerce.mappers;

import com.manideep.ecommerce.dtos.FakeStoreUserResponseDTO;
import com.manideep.ecommerce.dtos.UserDTO;

public class UserMapper {

  public static UserDTO toUserDTO(FakeStoreUserResponseDTO fakeUserDto) {
    return UserDTO.builder()
      .id(fakeUserDto.getId())
      .username(fakeUserDto.getUsername())
      .email(fakeUserDto.getEmail())
      .password(fakeUserDto.getPassword())
      .build();
  }
}
