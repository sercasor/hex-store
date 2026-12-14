package com.example.hex_store.UserMicroService.hexagon.usecase;

import com.example.hex_store.UserMicroService.hexagon.domain.model.User;


public interface IUserInteractor {
    User findProductById(Integer productId);
}
