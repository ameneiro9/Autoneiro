package com.tfg.coches.vehicle.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Vehicle {
    private Integer id;
    private String brand;
    private String model;
    private Integer power;
    private Integer engineCapacity;
    private String licensePlate;
    private Double price;
    private Integer km;
    private Date dateCreated;
    private String color;
    private String description;
    private Integer doors;
    private Boolean reserved;
    private TypeCar type;
    private FuelCar fuel;
    private TransmissionCar transmission;
    private FunctionCar function;
}
