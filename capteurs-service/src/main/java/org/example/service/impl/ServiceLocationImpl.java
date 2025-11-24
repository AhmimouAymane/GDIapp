package org.example.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.example.domain.dto.location.LocationCreateUpdateDto;
import org.example.domain.dto.location.LocationReadDto;
import org.example.domain.entity.Location;
import org.example.mapper.LocationMapper;
import org.example.repository.LocationRepository;
import org.example.service.IServiceLocation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ServiceLocationImpl implements IServiceLocation {
    
    private final LocationRepository locationRepository;
    private final LocationMapper locationMapper;
    
    @Autowired
    public ServiceLocationImpl(LocationRepository locationRepository, LocationMapper locationMapper) {
        this.locationRepository = locationRepository;
        this.locationMapper = locationMapper;
    }
    
    @Override
    public LocationReadDto createLocation(LocationCreateUpdateDto dto) {
        Location location = locationMapper.toEntity(dto);
        Location savedLocation = locationRepository.save(location);
        return locationMapper.toReadDto(savedLocation);
    }
    
    @Override
    @Transactional(readOnly = true)
    public LocationReadDto getLocationById(Long id) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Location not found: " + id));
        return locationMapper.toReadDto(location);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<LocationReadDto> getAllLocations() {
        return locationRepository.findAll().stream()
                .map(locationMapper::toReadDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public LocationReadDto updateLocation(Long id, LocationCreateUpdateDto dto) {
        Location existingLocation = locationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Location not found: " + id));
        locationMapper.partialUpdate(dto, existingLocation);
        Location updatedLocation = locationRepository.save(existingLocation);
        return locationMapper.toReadDto(updatedLocation);
    }
    
    @Override
    public void deleteLocation(Long id) {
        if (locationRepository.existsById(id)) {
            locationRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Location not found: " + id);
        }
    }
}

