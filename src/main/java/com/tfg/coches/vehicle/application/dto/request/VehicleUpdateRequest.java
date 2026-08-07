package com.tfg.coches.vehicle.application.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleUpdateRequest {
    private Double price;
    private Integer km;
    private Integer doors;
    private Integer typeId;
    private String description;
}
