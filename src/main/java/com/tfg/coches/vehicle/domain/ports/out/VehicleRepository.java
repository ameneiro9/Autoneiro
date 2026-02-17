package com.tfg.coches.vehicle.domain.ports.out;

import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.infrastructure.persistence.specification.VehicleFilter;
import com.tfg.coches.vehicle.infrastructure.request.VehicleUpdateRequest;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository {
    Vehicle save(Vehicle vehicle);

    Vehicle update(Integer id, VehicleUpdateRequest request);

    Vehicle findById(Integer id);

    Vehicle findByLicensePlate(String licensePlate);

    Vehicle reserve(Integer id);

    List<String> findAllBrands();

    List<String> findAllModelsByBrands(List<String> brands);

    List<Vehicle> findAll(VehicleFilter filter);

    void deleteById(Integer id);
}
