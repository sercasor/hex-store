package com.example.hex_store.UserMicroService.hexagon.infrastructure.rest.controller;

import com.example.hex_store.UserMicroService.common.UserDTO;
import com.example.hex_store.UserMicroService.hexagon.infrastructure.rest.mapper.UserDtoMapper;
import com.example.hex_store.UserMicroService.hexagon.usecase.IUserInteractor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserRestController {

    private final IUserInteractor userInteractor;

    @GetMapping("/{userId}")
    public UserDTO findUserByUserId(
        @PathVariable Integer userId
    ){
        return UserDtoMapper.fromUserToDTO(this.userInteractor.findProductById(userId));

    }
}
