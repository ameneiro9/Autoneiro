package com.tfg.coches.vehicle.domain.ports.in;

import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.infrastructure.persistence.specification.VehicleFilter;
import com.tfg.coches.vehicle.infrastructure.request.VehicleUpdateRequest;

import java.util.List;

public interface VehicleUseCase {

    Vehicle create(Vehicle vehicle);

    Vehicle edit(Integer id, VehicleUpdateRequest request);

    List<Vehicle> findAll(VehicleFilter filter);

    Vehicle getById(Integer id);

    Vehicle getByLicensePlate(String licensePlate);

    List<String> findAllBrands();

    List<String> findAllModelsByBrands(List<String> brands);

    Vehicle reserve(Integer id);

    void delete(Integer id);
}
