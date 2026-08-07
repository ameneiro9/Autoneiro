package com.tfg.coches.user.infrastructure.persistence.repository;

import com.tfg.coches.user.infrastructure.persistence.entity.RoleEntity;
import com.tfg.coches.user.infrastructure.persistence.entity.UserEntity;
import jakarta.transaction.Transactional;
import org.apache.catalina.LifecycleState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserJpaRepository extends JpaRepository<UserEntity, Integer> {

    Optional<UserEntity> findByUsername(String username);

    Optional<UserEntity> findByPhone(String phone);

    Optional<UserEntity> findByDni(String dni);

    Optional<UserEntity> findByEmail(String email);

    List<UserEntity> findByNameContainingIgnoreCase(String name);
}
