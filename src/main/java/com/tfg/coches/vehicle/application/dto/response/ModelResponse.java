package com.tfg.coches.vehicle.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ModelResponse {
    private Integer id;
    private String name;
    private BrandResponse brand;
}
