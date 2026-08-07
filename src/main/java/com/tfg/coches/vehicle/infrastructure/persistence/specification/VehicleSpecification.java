package com.tfg.coches.vehicle.infrastructure.persistence.specification;

import com.tfg.coches.vehicle.infrastructure.persistence.entity.VehicleEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class VehicleSpecification {

    public static Specification<VehicleEntity> byFilter(VehicleFilter filter) {

        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (filter.getBrandsIds() != null && !filter.getBrandsIds().isEmpty()) {
                predicates.add(
                        root.get("model")
                                .get("brand")
                                .get("id")
                                .in(filter.getBrandsIds())
                );
            }

            if (filter.getModelsIds() != null && !filter.getModelsIds().isEmpty()) {
                predicates.add(
                        root.get("model")
                                .get("id")
                                .in(filter.getModelsIds())
                );
            }

            if (filter.getPowerMin() != null) {
                predicates.add(
                        criteriaBuilder.greaterThanOrEqualTo(
                                root.get("power"),
                                filter.getPowerMin()
                        )
                );
            }

            if (filter.getPowerMax() != null) {
                predicates.add(
                        criteriaBuilder.lessThanOrEqualTo(
                                root.get("power"),
                                filter.getPowerMax()
                        )
                );
            }

            if (filter.getEngineCapacityMin() != null) {
                predicates.add(
                        criteriaBuilder.greaterThanOrEqualTo(
                                root.get("engineCapacity"),
                                filter.getEngineCapacityMin()
                        )
                );
            }

            if (filter.getEngineCapacityMax() != null) {
                predicates.add(
                        criteriaBuilder.lessThanOrEqualTo(
                                root.get("engineCapacity"),
                                filter.getEngineCapacityMax()
                        )
                );
            }

            if (filter.getPriceMin() != null) {
                predicates.add(
                        criteriaBuilder.greaterThanOrEqualTo(
                                root.get("price"),
                                filter.getPriceMin()
                        )
                );
            }

            if (filter.getPriceMax() != null) {
                predicates.add(
                        criteriaBuilder.lessThanOrEqualTo(
                                root.get("price"),
                                filter.getPriceMax()
                        )
                );
            }

            if (filter.getKmMin() != null) {
                predicates.add(
                        criteriaBuilder.greaterThanOrEqualTo(
                                root.get("km"),
                                filter.getKmMin()
                        )
                );
            }

            if (filter.getKmMax() != null) {
                predicates.add(
                        criteriaBuilder.lessThanOrEqualTo(
                                root.get("km"),
                                filter.getKmMax()
                        )
                );
            }

            if (filter.getFirstRegistrationDateFrom() != null) {
                predicates.add(
                        criteriaBuilder.greaterThanOrEqualTo(
                                root.get("firstRegistrationDate"),
                                filter.getFirstRegistrationDateFrom()
                        )
                );
            }

            if (filter.getFirstRegistrationDateTo() != null) {
                predicates.add(
                        criteriaBuilder.lessThanOrEqualTo(
                                root.get("firstRegistrationDate"),
                                filter.getFirstRegistrationDateTo()
                        )
                );
            }

            if (filter.getColorIds() != null && !filter.getColorIds().isEmpty()) {
                predicates.add(
                        root.get("color")
                                .get("id")
                                .in(filter.getColorIds())
                );
            }

            if (filter.getDoors() != null) {
                predicates.add(
                        criteriaBuilder.equal(
                                root.get("doors"),
                                filter.getDoors()
                        )
                );
            }

            if (filter.getReserved() != null) {
                predicates.add(
                        criteriaBuilder.equal(
                                root.get("reserved"),
                                filter.getReserved()
                        )
                );
            }

            if (filter.getTypeIds() != null && !filter.getTypeIds().isEmpty()) {
                predicates.add(
                        root.get("type")
                                .get("id")
                                .in(filter.getTypeIds())
                );
            }

            if (filter.getFuelIds() != null && !filter.getFuelIds().isEmpty()) {
                predicates.add(
                        root.get("fuel")
                                .get("id")
                                .in(filter.getFuelIds())
                );
            }

            if (filter.getTransmissionIds() != null && !filter.getTransmissionIds().isEmpty()) {
                predicates.add(
                        root.get("transmission")
                                .get("id")
                                .in(filter.getTransmissionIds())
                );
            }

            if (filter.getFunctionIds() != null && !filter.getFunctionIds().isEmpty()) {
                predicates.add(
                        root.get("function")
                                .get("id")
                                .in(filter.getFunctionIds())
                );
            }

            if (filter.getConditionIds() != null && !filter.getConditionIds().isEmpty()) {
                predicates.add(
                        root.get("condition")
                                .get("id")
                                .in(filter.getConditionIds())
                );
            }

            return criteriaBuilder.and(
                    predicates.toArray(new Predicate[0])
            );
        };
    }
}