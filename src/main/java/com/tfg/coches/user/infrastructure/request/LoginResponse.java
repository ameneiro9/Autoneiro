package com.tfg.coches.user.infrastructure.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {
    private Integer userId;
    private String username;
    private String name;
}
