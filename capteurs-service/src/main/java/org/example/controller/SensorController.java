package org.example.controller;

import jakarta.validation.Valid;
import org.example.domain.dto.sensor.SensorCreateUpdateDto;
import org.example.domain.dto.sensor.SensorReadDto;
import org.example.service.IServiceSensor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sensors")
@CrossOrigin(origins = "*")
public class SensorController {
    
    private final IServiceSensor serviceSensor;
    
    @Autowired
    public SensorController(IServiceSensor serviceSensor) {
        this.serviceSensor = serviceSensor;
    }
    
    @PostMapping
    public ResponseEntity<SensorReadDto> createSensor(@Valid @RequestBody SensorCreateUpdateDto dto) {
        SensorReadDto created = serviceSensor.createSensor(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<SensorReadDto> getSensorById(@PathVariable Long id) {
        SensorReadDto sensor = serviceSensor.getSensorById(id);
        return ResponseEntity.ok(sensor);
    }
    
    @GetMapping
    public ResponseEntity<List<SensorReadDto>> getAllSensors() {
        List<SensorReadDto> sensors = serviceSensor.getAllSensors();
        return ResponseEntity.ok(sensors);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<SensorReadDto> updateSensor(
            @PathVariable Long id,
            @Valid @RequestBody SensorCreateUpdateDto dto) {
        SensorReadDto updated = serviceSensor.updateSensor(id, dto);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSensor(@PathVariable Long id) {
        serviceSensor.deleteSensor(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/type/{sensorType}")
    public ResponseEntity<List<SensorReadDto>> getSensorsByType(@PathVariable String sensorType) {
        List<SensorReadDto> sensors = serviceSensor.getSensorsByType(sensorType);
        return ResponseEntity.ok(sensors);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<SensorReadDto>> getActiveSensors() {
        List<SensorReadDto> sensors = serviceSensor.getActiveSensors();
        return ResponseEntity.ok(sensors);
    }
    
    @GetMapping("/container/{containerId}")
    public ResponseEntity<List<SensorReadDto>> getSensorsByContainer(@PathVariable Long containerId) {
        List<SensorReadDto> sensors = serviceSensor.getSensorsByContainer(containerId);
        return ResponseEntity.ok(sensors);
    }
}

