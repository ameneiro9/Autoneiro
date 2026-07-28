package com.tfg.coches.vehicle.infrastructure.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleUpdateRequest {
    private Double price;
    private Integer km;
    private Integer doors;
    private TypeCar type;
    private String description;
}
