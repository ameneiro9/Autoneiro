package com.tfg.coches.vehicle.infrastructure.mapper;

import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.VehicleEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehicleMapper {

    Vehicle toDomain(VehicleEntity entity);

    VehicleEntity toEntity(Vehicle vehicle);

    List<Vehicle> toDomainList(List<VehicleEntity> vehicles);
}
