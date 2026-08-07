package com.tfg.coches.vehicle.infrastructure.mapper;

import com.tfg.coches.vehicle.application.dto.response.FunctionResponse;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.FunctionEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FunctionMapper {

    FunctionResponse toResponse(FunctionEntity entity);

    List<FunctionResponse> toResponseList(List<FunctionEntity> entities);
}
