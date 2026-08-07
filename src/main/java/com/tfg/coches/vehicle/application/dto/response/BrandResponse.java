package com.tfg.coches.vehicle.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class BrandResponse {
    private Integer id;
    private String name;
    private String country;
}
