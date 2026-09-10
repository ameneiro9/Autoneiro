package com.tfg.coches.vehicle.infrastructure.mapper;

import com.tfg.coches.vehicle.application.dto.response.ModelResponse;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.ModelEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring",
        uses = BrandMapper.class)
public interface ModelMapper {

    ModelResponse toResponse(ModelEntity entity);

    List<ModelResponse> toResponseList(List<ModelEntity> entities);
}
