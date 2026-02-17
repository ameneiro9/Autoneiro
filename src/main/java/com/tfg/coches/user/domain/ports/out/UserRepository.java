package com.tfg.coches.user.domain.ports.out;

import com.tfg.coches.user.domain.model.User;
import com.tfg.coches.user.infrastructure.request.LoginResponse;
import com.tfg.coches.user.infrastructure.request.UserUpdateRequest;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository {
    User save(User user);

    User update(Integer id, UserUpdateRequest request);

    User findById(Integer id);

    List<User> findAll();

    List<User> findByName(String name);

    User findByUsername(String username);

    LoginResponse login(String username, String password);

    void delete(Integer id);

    void addFavourite(Integer userId, Integer vehicleId);

    void removeFavourite(Integer userId, Integer vehicleId);

    void removeAllFavourite(Integer userId);


}
