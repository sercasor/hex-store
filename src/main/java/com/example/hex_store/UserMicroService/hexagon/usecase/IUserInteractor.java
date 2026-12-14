package com.example.hex_store.UserMicroService.hexagon.usecase;

import com.example.hex_store.UserMicroService.hexagon.domain.model.User;

//this is essentially a primary (driving) port whereas its implementation is a primary (driving) adapter but the naming convention in DDD is different
public interface IUserInteractor {
    User findProductById(Integer productId);
}
