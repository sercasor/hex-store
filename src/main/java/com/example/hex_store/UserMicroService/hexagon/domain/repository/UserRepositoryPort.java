package com.example.hex_store.UserMicroService.hexagon.domain.repository;

import com.example.hex_store.UserMicroService.hexagon.domain.model.User;

public interface UserRepositoryPort {

    public User findUserByID(Integer id);
}
