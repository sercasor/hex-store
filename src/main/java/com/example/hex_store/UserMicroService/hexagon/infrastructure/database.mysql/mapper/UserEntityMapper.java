package com.example.hex_store.UserMicroService.hexagon.infrastructure.database.mysql.mapper;

import com.example.hex_store.UserMicroService.hexagon.domain.model.User;
import com.example.hex_store.UserMicroService.hexagon.infrastructure.database.mysql.entity.UserHexaEntity;

public class UserEntityMapper {


    public static User fromEntityToUser(UserHexaEntity userHexaEntity) {
        return new User(userHexaEntity.getUserId(),
                userHexaEntity.getUserName(),
                userHexaEntity.getEmail(),
                userHexaEntity.getPassword()
        );
    }


}
