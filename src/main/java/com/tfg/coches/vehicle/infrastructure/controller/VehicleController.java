package com.tfg.coches.vehicle.infrastructure.controller;

import com.tfg.coches.vehicle.application.VehicleService;
import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.infrastructure.persistence.specification.VehicleFilter;
import com.tfg.coches.vehicle.infrastructure.request.VehicleUpdateRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "https://localhost:5173")
@RequestMapping("/vehicles")
@AllArgsConstructor
public class VehicleController {

    private VehicleService vehicleService;

    //Añadir vehiculos a la bd por el admin.
    @PostMapping("/create")
    public ResponseEntity<Vehicle> create(@RequestBody Vehicle vehicle) {
        return ResponseEntity.ok(vehicleService.create(vehicle));
    }

    //Actualizar algun vehiculo.
    @PutMapping("/update/{id}")
    public ResponseEntity<Vehicle> update(
            @PathVariable Integer id,
            @RequestBody VehicleUpdateRequest request) {
        return ResponseEntity.ok(vehicleService.edit(id, request));
    }

    //Listar todos los vehiculos
    @PostMapping("/listAll")
    public ResponseEntity<List<Vehicle>> findAll(@RequestBody(required = false) VehicleFilter filter) {
        List<Vehicle> vehicles = vehicleService.findAll(filter);
        return ResponseEntity.ok().body(vehicles);
    }

    //Listar todas las marcas disponibles
    @GetMapping("/brands")
    public ResponseEntity<List<String>> findAllBrands() {
        return ResponseEntity.ok(vehicleService.findAllBrands());
    }

    //Listar todos los modelos de las marcas elegidas
    @GetMapping("/models")
    public ResponseEntity<List<String>> findModelsByBrands(@RequestParam List<String> brands) {
        return ResponseEntity.ok(vehicleService.findAllModelsByBrands(brands));
    }

    //Obtener vehiculo por id.
    @GetMapping("/search_id/{id}")
    public ResponseEntity<Vehicle> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(vehicleService.getById(id));
    }

    //Buscar vehiculo por matricula para el admin
    @GetMapping("/search/license_plate")
    public ResponseEntity<Vehicle> findByLicensePlate(@RequestParam String licensePlate) {
        return ResponseEntity.ok(vehicleService.getByLicensePlate(licensePlate));
    }

    @PutMapping("/reserve/{id}")
    public ResponseEntity<Vehicle> reserve(@PathVariable Integer id) {
        return ResponseEntity.ok(vehicleService.reserve(id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Vehicle> delete(@PathVariable Integer id) {
        vehicleService.delete(id);
        return ResponseEntity.noContent().build();
    }


}
