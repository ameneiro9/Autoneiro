package com.tfg.coches.vehicle.infrastructure.mapper;

import com.tfg.coches.vehicle.application.dto.response.ConditionResponse;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.ConditionEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ConditionMapper {

    ConditionResponse toResponse(ConditionEntity entity);

    List<ConditionResponse> toResponseList(List<ConditionEntity> entities);
}