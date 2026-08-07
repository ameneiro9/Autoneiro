package com.tfg.coches.vehicle.infrastructure.persistence.repository;

import com.tfg.coches.vehicle.infrastructure.persistence.entity.FunctionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FunctionJpaRepository extends JpaRepository<FunctionEntity, Integer> {
}
