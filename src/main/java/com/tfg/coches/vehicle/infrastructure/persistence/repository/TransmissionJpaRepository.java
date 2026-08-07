package com.tfg.coches.vehicle.infrastructure.persistence.repository;

import com.tfg.coches.vehicle.infrastructure.persistence.entity.TransmissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransmissionJpaRepository extends JpaRepository<TransmissionEntity, Integer> {
}
