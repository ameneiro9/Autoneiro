package com.tfg.coches.user.application;

import com.tfg.coches.user.domain.model.User;
import com.tfg.coches.user.domain.ports.in.UserUseCase;
import com.tfg.coches.user.domain.ports.out.UserRepository;
import com.tfg.coches.user.infrastructure.request.LoginResponse;
import com.tfg.coches.user.infrastructure.request.UserUpdateRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService implements UserUseCase {

    private UserRepository userRepository;

    @Override
    public User create(User user) {
        return userRepository.save(user);
    }

    @Override
    public User edit(Integer id, UserUpdateRequest request) {
        return userRepository.update(id, request);
    }

    @Override
    public User findById(Integer id) {
        return userRepository.findById(id);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public List<User> findByName(String name) {
        return userRepository.findByName(name);
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public LoginResponse login(String username, String password) {
        return userRepository.login(username, password);
    }

    @Override
    public void delete(Integer id) {
        userRepository.delete(id);
    }

    @Override
    public void addFavourite(Integer userId, Integer vehicleId) {
        userRepository.addFavourite(userId, vehicleId);
    }

    @Override
    public void removeFavourite(Integer userId, Integer vehicleId) {
        userRepository.removeFavourite(userId, vehicleId);
    }

    @Override
    public void removeAllFavourites(Integer userId) {
        userRepository.removeAllFavourite(userId);
    }
}
