package com.tfg.coches.vehicle.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class Vehicle {
    private Integer id;
    private Integer modelId;
    private Integer power;
    private Integer engineCapacity;
    private String licensePlate;
    private Double price;
    private Integer km;
    private LocalDate firstRegistrationDate;
    private String description;
    private Integer doors;
    private Boolean reserved;
    private Integer colorId;
    private Integer typeId;
    private Integer fuelId;
    private Integer transmissionId;
    private Integer functionId;
    private Integer conditionId;
}
