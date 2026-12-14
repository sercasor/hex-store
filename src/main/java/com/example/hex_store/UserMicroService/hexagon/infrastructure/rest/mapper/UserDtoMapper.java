package com.example.hex_store.UserMicroService.hexagon.infrastructure.rest.mapper;

import com.example.hex_store.UserMicroService.common.UserDTO;
import com.example.hex_store.UserMicroService.hexagon.domain.model.User;

public class UserDtoMapper {

    public static UserDTO fromUserToDTO(User user){
        return new UserDTO(user.getUserName(), user.getEmail(), user.getId());
    }

}
