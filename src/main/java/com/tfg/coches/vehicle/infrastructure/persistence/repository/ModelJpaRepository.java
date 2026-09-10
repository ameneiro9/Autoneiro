package com.tfg.coches.vehicle.infrastructure.persistence.repository;

import com.tfg.coches.vehicle.infrastructure.persistence.entity.ModelEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModelJpaRepository extends JpaRepository<ModelEntity, Integer> {

    List<ModelEntity> findByBrandIdIn(List<Integer> brandIds);

}
