package com.tfg.coches.vehicle.infrastructure.persistence.specification;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class VehicleFilter {
    private List<String> brands;
    private List<String> models;
    private Integer powerMin;
    private Integer powerMax;
    private Integer engineCapacityMin;
    private Integer engineCapacityMax;
    private Double priceMin;
    private Double priceMax;
    private Integer kmMin;
    private Integer kmMax;
    private Date dateCreatedFrom;
    private Date dateCreatedTo;
    private List<String> colors;
    private Integer doors;
    private Boolean reserved;
    private TypeCar type;
    private FuelCar fuel;
    private TransmissionCar transmission;
    private FunctionCar function;
}
