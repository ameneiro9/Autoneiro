package com.tfg.coches.vehicle.infrastructure.persistence.specification;

import com.tfg.coches.vehicle.infrastructure.persistence.entity.VehicleEntity;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.criteria.Predicate;

public class VehicleSpecification {

    public static Specification<VehicleEntity> byFilter(VehicleFilter filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getBrands() != null && !filter.getBrands().isEmpty()) {
                predicates.add(root.get("brand").in(filter.getBrands()));
            }

            if (filter.getModels() != null && !filter.getModels().isEmpty()) {
                predicates.add(root.get("model").in(filter.getModels()));
            }

            if (filter.getPowerMin() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("power"), filter.getPowerMin()));
            }

            if (filter.getPowerMax() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("power"), filter.getPowerMax()));
            }

            if (filter.getEngineCapacityMin() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("engineCapacity"), filter.getEngineCapacityMin()));
            }

            if (filter.getEngineCapacityMax() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("engineCapacity"), filter.getEngineCapacityMax()));
            }

            if (filter.getPriceMin() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("price"), filter.getPriceMin()));
            }

            if (filter.getPriceMax() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), filter.getPriceMax()));
            }

            if (filter.getKmMin() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("km"), filter.getKmMin()));
            }

            if (filter.getKmMax() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("km"), filter.getKmMax()));
            }

            if (filter.getDateCreatedFrom() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("dateCreated"), filter.getDateCreatedFrom()));
            }

            if (filter.getDateCreatedTo() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("dateCreated"), filter.getDateCreatedTo()));
            }

            if (filter.getColors() != null && !filter.getColors().isEmpty()) {
                predicates.add(root.get("color").in(filter.getColors()));
            }

            if (filter.getDoors() != null) {
                predicates.add(criteriaBuilder.equal(root.get("doors"), filter.getDoors()));
            }

            if (filter.getReserved() != null) {
                predicates.add(criteriaBuilder.equal(root.get("reserved"), filter.getReserved()));
            }

            if (filter.getType() != null) {
                predicates.add(criteriaBuilder.equal(root.get("type"), filter.getType()));
            }

            if (filter.getFuel() != null) {
                predicates.add(criteriaBuilder.equal(root.get("fuel"), filter.getFuel()));
            }

            if (filter.getTransmission() != null) {
                predicates.add(criteriaBuilder.equal(root.get("transmission"), filter.getTransmission()));
            }

            if (filter.getFunction() != null) {
                predicates.add(criteriaBuilder.equal(root.get("function"), filter.getFunction()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
