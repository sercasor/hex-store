package com.example.hex_store.UserMicroService.hexagon.usecase;

import com.example.hex_store.UserMicroService.hexagon.domain.model.User;
import com.example.hex_store.UserMicroService.hexagon.domain.repository.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserInteractorImpl implements IUserInteractor{

    private final UserRepositoryPort userRepository;

    //TODO: FINISH WITH THE LOGIC
    @Override
    public User findProductById(Integer productId) {
        return this.userRepository.findUserByID(productId);
    }
}
