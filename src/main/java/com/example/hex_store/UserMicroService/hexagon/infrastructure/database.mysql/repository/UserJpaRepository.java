package com.example.hex_store.UserMicroService.hexagon.infrastructure.database.mysql.repository;

import com.example.hex_store.UserMicroService.hexagon.infrastructure.database.mysql.entity.UserHexaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserJpaRepository extends JpaRepository<UserHexaEntity, Long> {
    Optional<UserHexaEntity> findByProductId(Integer productId);

}
