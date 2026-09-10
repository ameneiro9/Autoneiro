package com.tfg.coches.vehicle.infrastructure.mapper;

import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.VehicleEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring",
        uses = ModelMapper.class)
public interface VehicleMapper {

    @Mapping(source = "model", target = "model")
    @Mapping(source = "color.id", target = "colorId")
    @Mapping(source = "type.id", target = "typeId")
    @Mapping(source = "fuel.id", target = "fuelId")
    @Mapping(source = "transmission.id", target = "transmissionId")
    @Mapping(source = "function.id", target = "functionId")
    @Mapping(source = "condition.id", target = "conditionId")
    Vehicle toDomain(VehicleEntity entity);

    VehicleEntity toEntity(Vehicle vehicle);

    List<Vehicle> toDomainList(List<VehicleEntity> vehicles);
}
