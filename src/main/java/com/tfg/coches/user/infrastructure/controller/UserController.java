package com.tfg.coches.user.infrastructure.controller;

import com.tfg.coches.user.application.UserService;
import com.tfg.coches.user.domain.model.User;
import com.tfg.coches.user.infrastructure.persistence.entity.UserEntity;
import com.tfg.coches.user.infrastructure.request.LoginRequest;
import com.tfg.coches.user.infrastructure.request.LoginResponse;
import com.tfg.coches.user.infrastructure.request.UserUpdateRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "https://localhost:5173")
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<User> create(@RequestBody User user) {
        return ResponseEntity.ok(userService.create(user));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<User> update(
            @PathVariable Integer id,
            @RequestBody UserUpdateRequest request) {
        return ResponseEntity.ok(userService.edit(id, request));
    }

    @GetMapping("/search_id/{id}")
    public ResponseEntity<User> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @GetMapping("/search_all")
    public ResponseEntity<List<User>> findAll() {
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/search_name")
    public ResponseEntity<List<User>> findByName(@RequestParam String name) {
        return ResponseEntity.ok(userService.findByName(name));
    }

    @GetMapping("/search_username")
    public ResponseEntity<User> findByUsername(@RequestParam String username) {
        return ResponseEntity.ok(userService.findByUsername(username));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<User> delete(@PathVariable Integer id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        try {
            LoginResponse response = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
    }

    @PostMapping("/{userId}/add_favourite/{vehicleId}")
    public ResponseEntity<User> addFavourite(@PathVariable Integer userId, @PathVariable Integer vehicleId) {
        userService.addFavourite(userId, vehicleId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{userId}/remove_favourite/{vehicleId}")
    public ResponseEntity<User> removeFavourite(@PathVariable Integer userId, @PathVariable Integer vehicleId) {
        userService.removeFavourite(userId, vehicleId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{userId}/removeAll_favourites")
    public ResponseEntity<User> removeAllFavourites(@PathVariable Integer userId) {
        userService.removeAllFavourites(userId);
        return ResponseEntity.ok().build();
    }

}
