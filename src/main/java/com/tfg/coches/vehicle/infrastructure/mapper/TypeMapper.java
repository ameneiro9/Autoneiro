package com.tfg.coches.vehicle.infrastructure.mapper;

import com.tfg.coches.vehicle.application.dto.response.TypeResponse;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.TypeEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TypeMapper {

    TypeResponse toResponse(TypeEntity entity);

    List<TypeResponse> toResponseList(List<TypeEntity> entities);
}