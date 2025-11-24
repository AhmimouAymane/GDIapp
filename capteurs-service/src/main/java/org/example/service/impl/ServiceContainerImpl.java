package org.example.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.example.domain.dto.container.ContainerCreateUpdateDto;
import org.example.domain.dto.container.ContainerReadDto;
import org.example.domain.entity.Container;
import org.example.domain.entity.Location;
import org.example.mapper.ContainerMapper;
import org.example.repository.ContainerRepository;
import org.example.repository.LocationRepository;
import org.example.service.IServiceContainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ServiceContainerImpl implements IServiceContainer {
    
    private final ContainerRepository containerRepository;
    private final LocationRepository locationRepository;
    private final ContainerMapper containerMapper;
    
    @Autowired
    public ServiceContainerImpl(ContainerRepository containerRepository,
                                LocationRepository locationRepository,
                                ContainerMapper containerMapper) {
        this.containerRepository = containerRepository;
        this.locationRepository = locationRepository;
        this.containerMapper = containerMapper;
    }
    
    @Override
    public ContainerReadDto createContainer(ContainerCreateUpdateDto dto) {
        Container container = containerMapper.toEntity(dto);
        
        // Récupérer la location
        Location location = locationRepository.findById(dto.getLocationId())
                .orElseThrow(() -> new EntityNotFoundException("Location not found: " + dto.getLocationId()));
        container.setLocation(location);
        
        Container savedContainer = containerRepository.save(container);
        return containerMapper.toReadDto(savedContainer);
    }
    
    @Override
    @Transactional(readOnly = true)
    public ContainerReadDto getContainerById(Long id) {
        Container container = containerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Container not found: " + id));
        return containerMapper.toReadDto(container);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ContainerReadDto> getAllContainers() {
        return containerRepository.findAll().stream()
                .map(containerMapper::toReadDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public ContainerReadDto updateContainer(Long id, ContainerCreateUpdateDto dto) {
        Container existingContainer = containerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Container not found: " + id));
        
        containerMapper.partialUpdate(dto, existingContainer);
        
        // Mettre à jour la location si nécessaire
        if (dto.getLocationId() != null) {
            Location location = locationRepository.findById(dto.getLocationId())
                    .orElseThrow(() -> new EntityNotFoundException("Location not found: " + dto.getLocationId()));
            existingContainer.setLocation(location);
        }
        
        Container updatedContainer = containerRepository.save(existingContainer);
        return containerMapper.toReadDto(updatedContainer);
    }
    
    @Override
    public void deleteContainer(Long id) {
        if (containerRepository.existsById(id)) {
            containerRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Container not found: " + id);
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ContainerReadDto> getContainersByType(String containerType) {
        return containerRepository.findByContainerType(containerType).stream()
                .map(containerMapper::toReadDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ContainerReadDto> getFullContainers() {
        return containerRepository.findFullContainers().stream()
                .map(containerMapper::toReadDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ContainerReadDto> getContainersByLocation(Long locationId) {
        return containerRepository.findByLocationId(locationId).stream()
                .map(containerMapper::toReadDto)
                .collect(Collectors.toList());
    }
}

