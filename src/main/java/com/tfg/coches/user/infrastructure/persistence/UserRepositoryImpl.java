package com.tfg.coches.user.infrastructure.persistence;

import com.tfg.coches.user.domain.model.User;
import com.tfg.coches.user.domain.ports.out.UserRepository;
import com.tfg.coches.user.infrastructure.helper.UserValidator;
import com.tfg.coches.user.infrastructure.mapper.UserMapper;
import com.tfg.coches.user.infrastructure.persistence.entity.RoleEntity;
import com.tfg.coches.user.infrastructure.persistence.entity.UserEntity;
import com.tfg.coches.user.infrastructure.persistence.repository.UserJpaRepository;
import com.tfg.coches.user.infrastructure.request.LoginResponse;
import com.tfg.coches.user.infrastructure.request.UserUpdateRequest;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.VehicleEntity;
import com.tfg.coches.vehicle.infrastructure.persistence.repository.VehicleJpaRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserJpaRepository userJpaRepository;
    private final VehicleJpaRepository vehicleJpaRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public User save(User user) {
        UserValidator.validateSave(user);

        if (userJpaRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }

        if (userJpaRepository.findByDni(user.getDni()).isPresent()) {
            throw new IllegalArgumentException("Dni already exists");
        }

        if (userJpaRepository.findByPhone(user.getPhone()).isPresent()) {
            throw new IllegalArgumentException("Phone already exists");
        }

        if (userJpaRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists");
        }
        //Asignamos el role

        UserEntity userEntity = userMapper.toEntity(user);

        RoleEntity role = new RoleEntity();
        role.setId(1);

        userEntity.setRole(role);

        UserEntity savedUser = userJpaRepository.save(userEntity);

        return userMapper.toDomain(savedUser);
    }

    @Override
    @Transactional
    public User update(Integer id, UserUpdateRequest request) {
        UserValidator.validateUpdate(request);

        UserEntity updatedUser = userJpaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        /*Comprobamos que los datos que permitimos actualizar no son iguales
        que los demas usuarios sin contar el nuestro propio. */
        userJpaRepository.findByUsername(request.getUsername())
                .filter(u -> !u.getId().equals(id))
                .ifPresent(u -> {
                    throw new IllegalArgumentException("Username already exists");
                });
        userJpaRepository.findByPhone(String.valueOf(request.getPhone()))
                .filter(u -> !u.getId().equals(id))
                .ifPresent(u -> {
                    throw new IllegalArgumentException("Phone already exists");
                });
        userJpaRepository.findByEmail(request.getEmail())
                .filter(u -> !u.getId().equals(id))
                .ifPresent(u -> {
                    throw new IllegalArgumentException("Email already exists");
                });

        updatedUser.setUsername(request.getUsername());
        updatedUser.setPhone(String.valueOf(request.getPhone()));
        updatedUser.setEmail(request.getEmail());
        updatedUser.setPassword(request.getPassword());
        updatedUser.setName(request.getName());

        return userMapper.toDomain(userJpaRepository.save(updatedUser));
    }

    @Override
    public User findById(Integer id) {
        return userMapper.toDomain(
                userJpaRepository.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("User not found"))
        );
    }

    @Override
    public List<User> findAll() {
        return userMapper.toDomainList(userJpaRepository.findAll());
    }

    @Override
    public List<User> findByName(String name) {

        return userMapper.toDomainList(userJpaRepository.findByNameContainingIgnoreCase(name));
    }

    @Override
    public User findByUsername(String username) {
        return userMapper.toDomain(
                userJpaRepository.findByUsername(username)
                        .orElseThrow(() -> new IllegalArgumentException("User not found"))
        );
    }

    @Override
    public LoginResponse login(String username, String password) {
        UserEntity loginUser = userJpaRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (!loginUser.getPassword().equals(password)) {
            throw new IllegalArgumentException("Wrong password");
        }

        return new LoginResponse(loginUser.getId(), loginUser.getUsername(), loginUser.getName());
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        if (!userJpaRepository.existsById(id)) {
            throw new IllegalArgumentException("User not found");
        }
        userJpaRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void addFavourite(Integer userId, Integer vehicleId) {
        UserEntity user = userJpaRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        VehicleEntity vehicle = vehicleJpaRepository.findById(vehicleId)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));

        user.getFavouriteVehicles().add(vehicle);
    }

    @Override
    @Transactional
    public void removeFavourite(Integer userId, Integer vehicleId) {
        UserEntity user = userJpaRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        VehicleEntity vehicle = vehicleJpaRepository.findById(vehicleId)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));

        user.getFavouriteVehicles().remove(vehicle);
    }

    @Override
    @Transactional
    public void removeAllFavourite(Integer userId) {
        UserEntity user = userJpaRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.getFavouriteVehicles().clear();
    }
}
