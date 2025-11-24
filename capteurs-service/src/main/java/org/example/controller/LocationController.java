package org.example.controller;

import jakarta.validation.Valid;
import org.example.domain.dto.location.LocationCreateUpdateDto;
import org.example.domain.dto.location.LocationReadDto;
import org.example.service.IServiceLocation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
@CrossOrigin(origins = "*")
public class LocationController {
    
    private final IServiceLocation serviceLocation;
    
    @Autowired
    public LocationController(IServiceLocation serviceLocation) {
        this.serviceLocation = serviceLocation;
    }
    
    @PostMapping
    public ResponseEntity<LocationReadDto> createLocation(@Valid @RequestBody LocationCreateUpdateDto dto) {
        LocationReadDto created = serviceLocation.createLocation(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<LocationReadDto> getLocationById(@PathVariable Long id) {
        LocationReadDto location = serviceLocation.getLocationById(id);
        return ResponseEntity.ok(location);
    }
    
    @GetMapping
    public ResponseEntity<List<LocationReadDto>> getAllLocations() {
        List<LocationReadDto> locations = serviceLocation.getAllLocations();
        return ResponseEntity.ok(locations);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<LocationReadDto> updateLocation(
            @PathVariable Long id,
            @Valid @RequestBody LocationCreateUpdateDto dto) {
        LocationReadDto updated = serviceLocation.updateLocation(id, dto);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLocation(@PathVariable Long id) {
        serviceLocation.deleteLocation(id);
        return ResponseEntity.noContent().build();
    }
}

