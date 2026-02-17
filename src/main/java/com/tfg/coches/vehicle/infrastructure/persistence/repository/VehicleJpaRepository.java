package com.tfg.coches.vehicle.infrastructure.persistence.repository;

import com.tfg.coches.vehicle.infrastructure.persistence.entity.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleJpaRepository extends JpaRepository<VehicleEntity, Integer>, JpaSpecificationExecutor<VehicleEntity> {

    Optional<VehicleEntity> findByLicensePlate(String licensePlate);

    @Query("SELECT DISTINCT v.brand FROM VehicleEntity v")
    List<String> findAllBrands();

    @Query("SELECT DISTINCT v.model FROM VehicleEntity v WHERE v.brand IN :brands")
    List<String> findAllModelsByBrands(@Param("brands") List<String> brands);
}
