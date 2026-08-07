package com.tfg.coches.vehicle.infrastructure.mapper;

import com.tfg.coches.vehicle.application.dto.response.BrandResponse;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.BrandEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BrandMapper {

    BrandResponse toResponse(BrandEntity entity);

    List<BrandResponse> toResponseList(List<BrandEntity> entities);
}
