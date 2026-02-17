package com.tfg.coches.vehicle.infrastructure.persistence.entity;

import com.tfg.coches.vehicle.domain.model.FuelCar;
import com.tfg.coches.vehicle.domain.model.FunctionCar;
import com.tfg.coches.vehicle.domain.model.TransmissionCar;
import com.tfg.coches.vehicle.domain.model.TypeCar;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "vehicles")
public class VehicleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "brand")
    private String brand;

    @Column(name = "model")
    private String model;

    @Column(name = "power")
    private Integer power;

    @Column(name = "engine_capacity")
    private Integer engineCapacity;

    @Column(name = "license_plate")
    private String licensePlate;

    @Column(name = "price")
    private Double price;

    @Column(name = "km")
    private Integer km;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_created")
    private Date dateCreated;

    @Column(name = "color")
    private String color;

    @Column(name = "description")
    private String description;

    @Column(name = "doors")
    private Integer doors;

    @Column(name = "reserved")
    private Boolean reserved;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private TypeCar type;

    @Enumerated(EnumType.STRING)
    @Column(name = "fuel")
    private FuelCar fuel;

    @Enumerated(EnumType.STRING)
    @Column(name = "transmission")
    private TransmissionCar transmission;

    @Enumerated(EnumType.STRING)
    @Column(name = "function")
    private FunctionCar function;
}
