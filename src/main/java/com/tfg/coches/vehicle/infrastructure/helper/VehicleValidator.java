package com.tfg.coches.vehicle.infrastructure.helper;

import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.application.dto.request.VehicleUpdateRequest;

public class VehicleValidator {
    //Creamos un archivo de validacion para no ensuciar de codigo excesivo en el IMPL

    public static void validateSave(Vehicle vehicle) {

        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }

        if (vehicle.getModelId() == null) {
            throw new IllegalArgumentException("ModelId cannot be null");
        }

        if (vehicle.getLicensePlate() == null || vehicle.getLicensePlate().isBlank()) {
            throw new IllegalArgumentException("License Plate cannot be null or blank");
        }

        if (vehicle.getPrice() == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }

        if (vehicle.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be a positive number");
        }

        if (vehicle.getKm() == null || vehicle.getKm() < 0) {
            throw new IllegalArgumentException("Km cannot be null and not negative");
        }

        if (vehicle.getFirstRegistrationDate() == null) {
            throw new IllegalArgumentException("Date created cannot be null");
        }

        if (vehicle.getColorId() == null) {
            throw new IllegalArgumentException("Color cannot be null or blank");
        }

        if (vehicle.getDescription() == null) {
            throw new IllegalArgumentException("Description cannot be null or blank");
        }

        if (vehicle.getDoors() == null) {
            throw new IllegalArgumentException("Doors cannot be null");
        }

        if (vehicle.getTypeId() == null) {
            throw new IllegalArgumentException("Type required");
        }

        if (vehicle.getFuelId() == null) {
            throw new IllegalArgumentException("Fuel required");
        }

        if (vehicle.getTransmissionId() == null) {
            throw new IllegalArgumentException("Transmission required");
        }

        if (vehicle.getFunctionId() == null) {
            throw new IllegalArgumentException("Function required");
        }

        if (vehicle.getConditionId() == null) {
            throw new IllegalArgumentException("Condition required");
        }
    }

    public static void validateUpdate(VehicleUpdateRequest request) {

        if (request.getPrice() == null || request.getPrice() <= 0) {
            throw new IllegalArgumentException("Price cannot be null and not negative");
        }

        if (request.getKm() == null || request.getKm() < 0) {
            throw new IllegalArgumentException("Km cannot be null and not negative");
        }

        if (request.getDoors() == null || request.getDoors() < 1) {
            throw new IllegalArgumentException("Doors cannot be null and must be at least 1");
        }

        if (request.getTypeId() == null) {
            throw new IllegalArgumentException("Type required");
        }

        if (request.getDescription() == null) {
            throw new IllegalArgumentException("Description cannot be null");
        }
    }
}
