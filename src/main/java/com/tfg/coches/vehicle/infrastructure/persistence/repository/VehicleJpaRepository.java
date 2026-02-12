package com.tfg.coches.vehicle.infrastructure.persistence.repository;

import com.tfg.coches.vehicle.infrastructure.persistence.entity.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VehicleJpaRepository extends JpaRepository<VehicleEntity, Integer>, JpaSpecificationExecutor<VehicleEntity> {

    Optional<VehicleEntity> findByLicensePlate(String licensePlate);
}
