package com.tfg.coches.user.infrastructure.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserUpdateRequest {
    private String username;
    private String password;
    private String name;
    private Integer phone;
    private String email;
}
