package com.tfg.coches.vehicle.infrastructure.mapper;

import com.tfg.coches.vehicle.application.dto.response.ColorResponse;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.ColorEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ColorMapper {

    ColorResponse toResponse(ColorEntity entity);

    List<ColorResponse> toResponseList(List<ColorEntity> entities);
}
