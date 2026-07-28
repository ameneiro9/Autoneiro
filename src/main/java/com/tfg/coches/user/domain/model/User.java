package com.tfg.coches.user.domain.model;

import com.tfg.coches.vehicle.domain.model.Vehicle;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
public class User {
    private Integer id;
    private String username;
    private String password;
    private String name;
    private String dni;
    private String phone;
    private String email;
    private Integer roleId;
    private Set<Vehicle> favouriteVehicles = new HashSet<>();
}
