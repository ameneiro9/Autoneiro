package com.tfg.coches.vehicle.domain.ports.in;

import com.tfg.coches.vehicle.application.dto.response.*;
import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.infrastructure.persistence.specification.VehicleFilter;
import com.tfg.coches.vehicle.application.dto.request.VehicleUpdateRequest;

import java.util.List;

public interface VehicleUseCase {

    Vehicle create(Vehicle vehicle);

    Vehicle edit(Integer id, VehicleUpdateRequest request);

    List<Vehicle> findAll(VehicleFilter filter);

    Vehicle getById(Integer id);

    Vehicle getByLicensePlate(String licensePlate);

    List<BrandResponse> findAllBrands();

    List<ModelResponse> findAllModelsByBrand(List<Integer> brandIds);

    List<ColorResponse> findAllColors();

    List<TypeResponse> findAllTypes();

    List<FuelResponse> findAllFuels();

    List<TransmissionResponse> findAllTransmissions();

    List<FunctionResponse> findAllFunctions();

    List<ConditionResponse> findAllConditions();

    Vehicle reserve(Integer id);

    void delete(Integer id);
}
