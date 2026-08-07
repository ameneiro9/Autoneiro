package com.tfg.coches.vehicle.infrastructure.persistence.specification;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class VehicleFilter {
    private List<Integer> brandsIds;
    private List<Integer> modelsIds;

    private Integer powerMin;
    private Integer powerMax;

    private Integer engineCapacityMin;
    private Integer engineCapacityMax;

    private Double priceMin;
    private Double priceMax;

    private Integer kmMin;
    private Integer kmMax;

    private LocalDate firstRegistrationDateFrom;
    private LocalDate firstRegistrationDateTo;

    private Integer doors;

    private Boolean reserved;

    private List<Integer> colorIds;
    private List<Integer> typeIds;
    private List<Integer> fuelIds;
    private List<Integer> transmissionIds;
    private List<Integer> functionIds;
    private List<Integer> conditionIds;
}
