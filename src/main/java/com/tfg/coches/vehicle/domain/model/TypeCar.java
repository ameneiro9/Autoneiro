package com.tfg.coches.vehicle.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum TypeCar {
    SEDAN("Sedan"),
    HATCHBACK("Hatchback"),
    SUV("Suv"),
    ALL_TERRAIN("4x4"),
    COUPE("Coupe"),
    VAN("Van");

    private String nameTypeCar;
}
