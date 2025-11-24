package org.example.service;

import org.example.domain.dto.location.LocationCreateUpdateDto;
import org.example.domain.dto.location.LocationReadDto;

import java.util.List;

public interface IServiceLocation {
    LocationReadDto createLocation(LocationCreateUpdateDto dto);
    LocationReadDto getLocationById(Long id);
    List<LocationReadDto> getAllLocations();
    LocationReadDto updateLocation(Long id, LocationCreateUpdateDto dto);
    void deleteLocation(Long id);
}

