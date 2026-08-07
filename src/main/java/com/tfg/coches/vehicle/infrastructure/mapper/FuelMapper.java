package com.tfg.coches.vehicle.infrastructure.mapper;

import com.tfg.coches.vehicle.application.dto.response.FuelResponse;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.FuelEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FuelMapper {

    FuelResponse toResponse(FuelEntity entity);

    List<FuelResponse> toResponseList(List<FuelEntity> entities);
}