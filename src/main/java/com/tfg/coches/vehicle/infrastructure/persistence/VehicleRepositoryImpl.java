package com.tfg.coches.vehicle.infrastructure.persistence;

import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.domain.ports.out.VehicleRepository;
import com.tfg.coches.vehicle.infrastructure.helper.VehicleValidator;
import com.tfg.coches.vehicle.infrastructure.mapper.VehicleMapper;
import com.tfg.coches.vehicle.infrastructure.persistence.entity.VehicleEntity;
import com.tfg.coches.vehicle.infrastructure.persistence.repository.VehicleJpaRepository;
import com.tfg.coches.vehicle.infrastructure.persistence.specification.VehicleFilter;
import com.tfg.coches.vehicle.infrastructure.persistence.specification.VehicleSpecification;
import com.tfg.coches.vehicle.infrastructure.request.VehicleUpdateRequest;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class VehicleRepositoryImpl implements VehicleRepository {

    private final VehicleJpaRepository vehicleJpaRepository;
    private final VehicleMapper vehicleMapper;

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
        //Asignamos al estado reserved false
        vehicle.setReserved(false);
        return vehicleMapper.toDomain(vehicleJpaRepository.save(vehicleMapper.toEntity(vehicle)));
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
        updatedVehicle.setType(request.getType());
        updatedVehicle.setDescription(request.getDescription());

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
    public List<String> findAllBrands() {
        return vehicleJpaRepository.findAllBrands();
    }

    @Override
    public List<String> findAllModelsByBrands(List<String> brands) {
        return vehicleJpaRepository.findAllModelsByBrands(brands);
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
