package com.tfg.coches.vehicle.infrastructure.mapper;

import com.tfg.coches.vehicle.application.dto.response.TransmissionResponse;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.TransmissionEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TransmissionMapper {

    TransmissionResponse toResponse(TransmissionEntity entity);

    List<TransmissionResponse> toResponseList(List<TransmissionEntity> entities);
}
