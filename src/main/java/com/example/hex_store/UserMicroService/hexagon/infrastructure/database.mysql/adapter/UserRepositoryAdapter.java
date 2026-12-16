package com.example.hex_store.UserMicroService.hexagon.infrastructure.database.mysql.adapter;

import com.example.hex_store.UserMicroService.hexagon.domain.model.User;
import com.example.hex_store.UserMicroService.hexagon.domain.repository.UserRepositoryPort;
import com.example.hex_store.UserMicroService.hexagon.infrastructure.database.mysql.entity.UserHexaEntity;
import com.example.hex_store.UserMicroService.hexagon.infrastructure.database.mysql.mapper.UserEntityMapper;
import com.example.hex_store.UserMicroService.hexagon.infrastructure.database.mysql.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor //the UserJpaRepo has to get initialized so we either create a constructor
// or this Lombok annotation is added
public class UserRepositoryAdapter implements UserRepositoryPort {
    private final UserJpaRepository userJpaRepository;
    @Override
    public User findUserByID(Integer id) {
        return this.userJpaRepository.findByUserId(id)
                //applies a method to the obtained object (the Optional that contains the UserHexaEntity) so a User (domain) is obtained
                .map(UserEntityMapper::fromEntityToUser)
                .orElseThrow(() -> new NoSuchElementException("User not found"));
    }
}
