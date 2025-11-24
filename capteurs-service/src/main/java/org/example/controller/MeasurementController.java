package org.example.controller;

import jakarta.validation.Valid;
import org.example.domain.dto.measurement.MeasurementCreateUpdateDto;
import org.example.domain.dto.measurement.MeasurementReadDto;
import org.example.service.IServiceMeasurement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/measurements")
@CrossOrigin(origins = "*")
public class MeasurementController {
    
    private final IServiceMeasurement serviceMeasurement;
    
    @Autowired
    public MeasurementController(IServiceMeasurement serviceMeasurement) {
        this.serviceMeasurement = serviceMeasurement;
    }
    
    @PostMapping
    public ResponseEntity<MeasurementReadDto> createMeasurement(@Valid @RequestBody MeasurementCreateUpdateDto dto) {
        MeasurementReadDto created = serviceMeasurement.createMeasurement(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MeasurementReadDto> getMeasurementById(@PathVariable Long id) {
        MeasurementReadDto measurement = serviceMeasurement.getMeasurementById(id);
        return ResponseEntity.ok(measurement);
    }
    
    @GetMapping
    public ResponseEntity<List<MeasurementReadDto>> getAllMeasurements() {
        List<MeasurementReadDto> measurements = serviceMeasurement.getAllMeasurements();
        return ResponseEntity.ok(measurements);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MeasurementReadDto> updateMeasurement(
            @PathVariable Long id,
            @Valid @RequestBody MeasurementCreateUpdateDto dto) {
        MeasurementReadDto updated = serviceMeasurement.updateMeasurement(id, dto);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMeasurement(@PathVariable Long id) {
        serviceMeasurement.deleteMeasurement(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/sensor/{sensorId}")
    public ResponseEntity<List<MeasurementReadDto>> getMeasurementsBySensor(@PathVariable Long sensorId) {
        List<MeasurementReadDto> measurements = serviceMeasurement.getMeasurementsBySensor(sensorId);
        return ResponseEntity.ok(measurements);
    }
    
    @GetMapping("/container/{containerId}")
    public ResponseEntity<List<MeasurementReadDto>> getMeasurementsByContainer(@PathVariable Long containerId) {
        List<MeasurementReadDto> measurements = serviceMeasurement.getMeasurementsByContainer(containerId);
        return ResponseEntity.ok(measurements);
    }
    
    @GetMapping("/date-range")
    public ResponseEntity<List<MeasurementReadDto>> getMeasurementsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant end) {
        List<MeasurementReadDto> measurements = serviceMeasurement.getMeasurementsByDateRange(start, end);
        return ResponseEntity.ok(measurements);
    }
    
    @GetMapping("/container/{containerId}/latest")
    public ResponseEntity<MeasurementReadDto> getLatestMeasurementByContainer(@PathVariable Long containerId) {
        MeasurementReadDto measurement = serviceMeasurement.getLatestMeasurementByContainer(containerId);
        return ResponseEntity.ok(measurement);
    }
    
    @GetMapping("/sensor/{sensorId}/latest")
    public ResponseEntity<MeasurementReadDto> getLatestMeasurementBySensor(@PathVariable Long sensorId) {
        MeasurementReadDto measurement = serviceMeasurement.getLatestMeasurementBySensor(sensorId);
        return ResponseEntity.ok(measurement);
    }
}

