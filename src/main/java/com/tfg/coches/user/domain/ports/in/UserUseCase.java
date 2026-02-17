package com.tfg.coches.user.domain.ports.in;

import com.tfg.coches.user.domain.model.User;
import com.tfg.coches.user.infrastructure.request.LoginResponse;
import com.tfg.coches.user.infrastructure.request.UserUpdateRequest;

import java.util.List;

public interface UserUseCase {

    User create(User user);

    User edit(Integer id, UserUpdateRequest request);

    List<User> findAll();

    User findById(Integer id);

    List<User> findByName(String name);

    User findByUsername(String username);

    LoginResponse login(String username, String password);

    void delete(Integer id);

    void addFavourite(Integer userId, Integer vehicleId);

    void removeFavourite(Integer userId, Integer vehicleId);

    void removeAllFavourites(Integer userId);
}
