package com.tfg.coches.vehicle.infrastructure.controller;

import com.tfg.coches.vehicle.application.VehicleService;
import com.tfg.coches.vehicle.application.dto.response.*;
import com.tfg.coches.vehicle.domain.model.Vehicle;
import com.tfg.coches.vehicle.infrastructure.persistence.specification.VehicleFilter;
import com.tfg.coches.vehicle.application.dto.request.VehicleUpdateRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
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
    public ResponseEntity<List<BrandResponse>> findAllBrands() {
        return ResponseEntity.ok(vehicleService.findAllBrands());
    }

    //Listar todos los modelos de las marcas elegidas
    @GetMapping("/models")
    public ResponseEntity<List<ModelResponse>> findAllModelsByBrand(@RequestParam List<Integer> brandIds) {
        return ResponseEntity.ok(vehicleService.findAllModelsByBrand(brandIds));
    }

    //Listar todos las propiedades del vehiculo elegibles disponibles
    @GetMapping("/colors")
    public ResponseEntity<List<ColorResponse>> findAllColorsByBrand() {
        return ResponseEntity.ok(vehicleService.findAllColors());
    }

    @GetMapping("/types")
    public ResponseEntity<List<TypeResponse>> findAllTypes() {
        return ResponseEntity.ok(vehicleService.findAllTypes());
    }

    @GetMapping("/fuels")
    public ResponseEntity<List<FuelResponse>> findAllFuels() {
        return ResponseEntity.ok(vehicleService.findAllFuels());
    }

    @GetMapping("/transmissions")
    public ResponseEntity<List<TransmissionResponse>> findAllTransmissions() {
        return ResponseEntity.ok(vehicleService.findAllTransmissions());
    }

    @GetMapping("/functions")
    public ResponseEntity<List<FunctionResponse>> findAllFunctions() {
        return ResponseEntity.ok(vehicleService.findAllFunctions());
    }

    @GetMapping("/conditions")
    public ResponseEntity<List<ConditionResponse>> findAllConditions() {
        return ResponseEntity.ok(vehicleService.findAllConditions());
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
