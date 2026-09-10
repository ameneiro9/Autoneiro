package com.tfg.coches.vehicle.infrastructure.persistence;

import com.tfg.coches.vehicle.application.dto.response.*;
import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.domain.ports.out.VehicleRepository;
import com.tfg.coches.vehicle.infrastructure.helper.VehicleEntityResolver;
import com.tfg.coches.vehicle.infrastructure.helper.VehicleValidator;
import com.tfg.coches.vehicle.infrastructure.mapper.*;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.BrandEntity;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.ModelEntity;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.VehicleEntity;
import com.tfg.coches.vehicle.infrastructure.persistence.repository.*;
import com.tfg.coches.vehicle.infrastructure.persistence.specification.VehicleFilter;
import com.tfg.coches.vehicle.infrastructure.persistence.specification.VehicleSpecification;
import com.tfg.coches.vehicle.application.dto.request.VehicleUpdateRequest;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class VehicleRepositoryImpl implements VehicleRepository {

    private final VehicleJpaRepository vehicleJpaRepository;
    private final BrandJpaRepository brandJpaRepository;
    private final ModelJpaRepository modelJpaRepository;
    private final ColorJpaRepository colorJpaRepository;
    private final TypeJpaRepository typeJpaRepository;
    private final FuelJpaRepository fuelJpaRepository;
    private final TransmissionJpaRepository transmissionJpaRepository;
    private final FunctionJpaRepository functionJpaRepository;
    private final ConditionJpaRepository conditionJpaRepository;
    private final VehicleMapper vehicleMapper;
    private final BrandMapper brandMapper;
    private final ModelMapper modelMapper;
    private final ColorMapper colorMapper;
    private final TypeMapper typeMapper;
    private final FuelMapper fuelMapper;
    private final TransmissionMapper transmissionMapper;
    private final FunctionMapper functionMapper;
    private final ConditionMapper conditionMapper;
    private final VehicleEntityResolver vehicleEntityResolver;

    @Override
    @Transactional
    public Vehicle save(Vehicle vehicle) {
        //Llamamos al archivo validador creado para validar
        VehicleValidator.validateSave(vehicle);

        //Comprobamos en la base de datos si el id o la matricula ya existe.
        if (vehicle.getId() != null && vehicleJpaRepository.existsById(vehicle.getId())) {
            throw new IllegalArgumentException("Vehicle already exists");
        }

        if (vehicleJpaRepository.findByLicensePlate(vehicle.getLicensePlate()).isPresent()) {
            throw new IllegalArgumentException("License plate already exists");
        }

        vehicle.setReserved(false);

        VehicleEntity vehicleEntity = vehicleMapper.toEntity(vehicle);
        vehicleEntityResolver.resolve(vehicle, vehicleEntity);
        VehicleEntity savedVehicle = vehicleJpaRepository.save(vehicleEntity);
        return vehicleMapper.toDomain(savedVehicle);
    }

    @Override
    @Transactional
    public Vehicle update(Integer id, VehicleUpdateRequest request) {
        //Validamos los datos
        VehicleValidator.validateUpdate(request);

        //Comprobamos si existe y obtenemos el vehiculo si exsite
        VehicleEntity updatedVehicle = vehicleJpaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle does not exist"));

        updatedVehicle.setPrice(request.getPrice());
        updatedVehicle.setKm(request.getKm());
        updatedVehicle.setDoors(request.getDoors());
        updatedVehicle.setDescription(request.getDescription());

        vehicleEntityResolver.resolveType(request, updatedVehicle);

        return vehicleMapper.toDomain(vehicleJpaRepository.save(updatedVehicle));
    }

    @Override
    public Vehicle findById(Integer id) {

        return vehicleMapper.toDomain(
                vehicleJpaRepository.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Vehicle does not exist"))
        );
    }

    @Override
    public Vehicle findByLicensePlate(String licensePlate) {

        return vehicleMapper.toDomain(
                vehicleJpaRepository.findByLicensePlate(licensePlate)
                        .orElseThrow(() -> new IllegalArgumentException("License plate does not exist"))
        );
    }

    @Override
    @Transactional
    public Vehicle reserve(Integer id) {

        VehicleEntity reserveVehicle = vehicleJpaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle does not exist"));

        //Comprobamos en que situacion esta el vehiculo
        if (reserveVehicle.getReserved()) {
            reserveVehicle.setReserved(false);
        } else {

            reserveVehicle.setReserved(true);
        }
        return vehicleMapper.toDomain(vehicleJpaRepository.save(reserveVehicle));
    }

    @Override
    public List<BrandResponse> findAllBrands() {
        return brandMapper.toResponseList(brandJpaRepository.findAll());
    }

    @Override
    public List<ModelResponse> findAllModelsByBrand(List<Integer> brandIds) {
        return modelMapper.toResponseList(modelJpaRepository.findByBrandIdIn(brandIds));
    }

    @Override
    public List<ColorResponse> findAllColors() {
        return colorMapper.toResponseList(colorJpaRepository.findAll());
    }

    @Override
    public List<TypeResponse> findAllTypes() {
        return typeMapper.toResponseList(typeJpaRepository.findAll());
    }

    @Override
    public List<FuelResponse> findAllFuels() {
        return fuelMapper.toResponseList(fuelJpaRepository.findAll());
    }

    @Override
    public List<TransmissionResponse> findAllTransmissions() {
        return transmissionMapper.toResponseList(transmissionJpaRepository.findAll());
    }

    @Override
    public List<FunctionResponse> findAllFunctions() {
        return functionMapper.toResponseList(functionJpaRepository.findAll());
    }

    @Override
    public List<ConditionResponse> findAllConditions() {
        return conditionMapper.toResponseList(conditionJpaRepository.findAll());
    }

    @Override
    public List<Vehicle> findAll(VehicleFilter filter) {

        //Si queremos mostrar todos los vehiculos le damos un filtro vacio
        if (filter == null) filter = new VehicleFilter();

        List<VehicleEntity> vehicles = vehicleJpaRepository.findAll(VehicleSpecification.byFilter(filter));

        return vehicleMapper.toDomainList(vehicles);
    }


    @Override
    @Transactional
    public void deleteById(Integer id) {
        vehicleJpaRepository.deleteById(id);
    }
}
