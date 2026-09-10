package com.tfg.coches.vehicle.domain.ports.out;

import com.tfg.coches.vehicle.application.dto.response.*;
import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.BrandEntity;
import com.tfg.coches.vehicle.infrastructure.persistence.specification.VehicleFilter;
import com.tfg.coches.vehicle.application.dto.request.VehicleUpdateRequest;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository {
    Vehicle save(Vehicle vehicle);

    Vehicle update(Integer id, VehicleUpdateRequest request);

    Vehicle findById(Integer id);

    Vehicle findByLicensePlate(String licensePlate);

    Vehicle reserve(Integer id);

    List<BrandResponse> findAllBrands();

    List<ModelResponse> findAllModelsByBrand(List<Integer> brandIds);

    List<ColorResponse> findAllColors();

    List<TypeResponse> findAllTypes();

    List<FuelResponse> findAllFuels();

    List<TransmissionResponse> findAllTransmissions();

    List<FunctionResponse> findAllFunctions();

    List<ConditionResponse> findAllConditions();

    List<Vehicle> findAll(VehicleFilter filter);

    void deleteById(Integer id);
}
