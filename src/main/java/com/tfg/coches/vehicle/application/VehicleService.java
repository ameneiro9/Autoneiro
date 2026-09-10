package com.tfg.coches.vehicle.application;

import com.tfg.coches.vehicle.application.dto.response.*;
import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.domain.ports.in.VehicleUseCase;
import com.tfg.coches.vehicle.domain.ports.out.VehicleRepository;
import com.tfg.coches.vehicle.infrastructure.persistence.specification.VehicleFilter;
import com.tfg.coches.vehicle.application.dto.request.VehicleUpdateRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class VehicleService implements VehicleUseCase {

    private final VehicleRepository vehicleRepository;

    @Override
    public Vehicle create(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    @Override
    public Vehicle edit(Integer id, VehicleUpdateRequest request) {
        return vehicleRepository.update(id, request);
    }

    @Override
    public List<Vehicle> findAll(VehicleFilter filter) {
        return vehicleRepository.findAll(filter);
    }

    @Override
    public Vehicle getById(Integer id) {
        return vehicleRepository.findById(id);
    }

    @Override
    public Vehicle getByLicensePlate(String licensePlate) {
        return vehicleRepository.findByLicensePlate(licensePlate);
    }

    @Override
    public List<BrandResponse> findAllBrands() {
        return vehicleRepository.findAllBrands();
    }

    @Override
    public List<ModelResponse> findAllModelsByBrand(List<Integer> brandIds) {
        return vehicleRepository.findAllModelsByBrand(brandIds);
    }

    @Override
    public List<ColorResponse> findAllColors() {
        return vehicleRepository.findAllColors();
    }

    @Override
    public List<TypeResponse> findAllTypes() {
        return vehicleRepository.findAllTypes();
    }

    @Override
    public List<FuelResponse> findAllFuels() {
        return vehicleRepository.findAllFuels();
    }

    @Override
    public List<TransmissionResponse> findAllTransmissions() {
        return vehicleRepository.findAllTransmissions();
    }

    @Override
    public List<FunctionResponse> findAllFunctions() {
        return vehicleRepository.findAllFunctions();
    }

    @Override
    public List<ConditionResponse> findAllConditions() {
        return vehicleRepository.findAllConditions();
    }

    @Override
    public Vehicle reserve(Integer id) {
        return vehicleRepository.reserve(id);
    }

    @Override
    public void delete(Integer id) {
        vehicleRepository.deleteById(id);
    }
}
