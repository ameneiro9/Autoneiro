package com.tfg.coches.vehicle.infrastructure.helper;

import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.VehicleEntity;
import com.tfg.coches.vehicle.infrastructure.persistence.repository.*;
import com.tfg.coches.vehicle.application.dto.request.VehicleUpdateRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class VehicleEntityResolver {


    private final ModelJpaRepository modelJpaRepository;
    private final ColorJpaRepository colorJpaRepository;
    private final TypeJpaRepository typeJpaRepository;
    private final FuelJpaRepository fuelJpaRepository;
    private final TransmissionJpaRepository transmissionJpaRepository;
    private final FunctionJpaRepository functionJpaRepository;
    private final ConditionJpaRepository conditionJpaRepository;

    public void resolve(Vehicle vehicle, VehicleEntity vehicleEntity) {


        vehicleEntity.setModel(
                modelJpaRepository.findById(vehicle.getModel().getId())
                        .orElseThrow(() -> new IllegalArgumentException("Model not found"))
        );

        vehicleEntity.setColor(
                colorJpaRepository.findById(vehicle.getColorId())
                        .orElseThrow(() -> new IllegalArgumentException("Color not found"))
        );

        vehicleEntity.setFuel(
                fuelJpaRepository.findById(vehicle.getFuelId())
                        .orElseThrow(() -> new IllegalArgumentException("Fuel not found"))
        );

        vehicleEntity.setTransmission(
                transmissionJpaRepository.findById(vehicle.getTransmissionId())
                        .orElseThrow(() -> new IllegalArgumentException("Transmission not found"))
        );

        vehicleEntity.setType(
                typeJpaRepository.findById(vehicle.getTypeId())
                        .orElseThrow(() -> new IllegalArgumentException("Type not found"))
        );

        vehicleEntity.setFunction(
                functionJpaRepository.findById(vehicle.getFunctionId())
                        .orElseThrow(() -> new IllegalArgumentException("Function not found"))
        );

        vehicleEntity.setCondition(
                conditionJpaRepository.findById(vehicle.getConditionId())
                        .orElseThrow(() -> new IllegalArgumentException("Condition not found"))
        );
    }

    public void resolveType(VehicleUpdateRequest request, VehicleEntity vehicleEntity) {

        vehicleEntity.setType(
                typeJpaRepository.findById(request.getTypeId())
                        .orElseThrow(() -> new IllegalArgumentException("Type not found"))
        );
    }
}
