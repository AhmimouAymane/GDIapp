package org.example.controller;

import jakarta.validation.Valid;
import org.example.domain.dto.container.ContainerCreateUpdateDto;
import org.example.domain.dto.container.ContainerReadDto;
import org.example.service.IServiceContainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/containers")
@CrossOrigin(origins = "*")
public class ContainerController {
    
    private final IServiceContainer serviceContainer;
    
    @Autowired
    public ContainerController(IServiceContainer serviceContainer) {
        this.serviceContainer = serviceContainer;
    }
    
    @PostMapping
    public ResponseEntity<ContainerReadDto> createContainer(@Valid @RequestBody ContainerCreateUpdateDto dto) {
        ContainerReadDto created = serviceContainer.createContainer(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ContainerReadDto> getContainerById(@PathVariable Long id) {
        ContainerReadDto container = serviceContainer.getContainerById(id);
        return ResponseEntity.ok(container);
    }
    
    @GetMapping
    public ResponseEntity<List<ContainerReadDto>> getAllContainers() {
        List<ContainerReadDto> containers = serviceContainer.getAllContainers();
        return ResponseEntity.ok(containers);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ContainerReadDto> updateContainer(
            @PathVariable Long id,
            @Valid @RequestBody ContainerCreateUpdateDto dto) {
        ContainerReadDto updated = serviceContainer.updateContainer(id, dto);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContainer(@PathVariable Long id) {
        serviceContainer.deleteContainer(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/type/{containerType}")
    public ResponseEntity<List<ContainerReadDto>> getContainersByType(@PathVariable String containerType) {
        List<ContainerReadDto> containers = serviceContainer.getContainersByType(containerType);
        return ResponseEntity.ok(containers);
    }
    
    @GetMapping("/full")
    public ResponseEntity<List<ContainerReadDto>> getFullContainers() {
        List<ContainerReadDto> containers = serviceContainer.getFullContainers();
        return ResponseEntity.ok(containers);
    }
    
    @GetMapping("/location/{locationId}")
    public ResponseEntity<List<ContainerReadDto>> getContainersByLocation(@PathVariable Long locationId) {
        List<ContainerReadDto> containers = serviceContainer.getContainersByLocation(locationId);
        return ResponseEntity.ok(containers);
    }
}

