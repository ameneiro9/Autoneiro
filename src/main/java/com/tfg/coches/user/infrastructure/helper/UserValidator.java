package com.tfg.coches.user.infrastructure.helper;

import com.tfg.coches.user.domain.model.User;
import com.tfg.coches.user.infrastructure.request.UserUpdateRequest;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserValidator {

    public static void validateSave(User user) {

        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        if (user.getUsername() == null) {
            throw new IllegalArgumentException("Username cannot be null");
        }

        if (user.getPassword() == null) {
            throw new IllegalArgumentException("Password cannot be null");
        }

        if (user.getName() == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }

        if (user.getEmail() == null) {
            throw new IllegalArgumentException("Email cannot be null");
        }

        if (user.getDni() == null) {
            throw new IllegalArgumentException("Dni cannot be null");
        }

        if (user.getPhone() == null) {
            throw new IllegalArgumentException("Phone cannot be null");
        }
    }

    public static void validateUpdate(UserUpdateRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        if (request.getUsername() == null) {
            throw new IllegalArgumentException("Username cannot be null");
        }

        if (request.getPassword() == null) {
            throw new IllegalArgumentException("Password cannot be null");
        }

        if (request.getName() == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }

        if (request.getEmail() == null) {
            throw new IllegalArgumentException("Email cannot be null");
        }

        if (request.getPhone() == null) {
            throw new IllegalArgumentException("Phone cannot be null");
        }
    }
}
