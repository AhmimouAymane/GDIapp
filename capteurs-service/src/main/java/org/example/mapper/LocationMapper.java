package org.example.mapper;

import org.example.domain.dto.location.LocationCreateUpdateDto;
import org.example.domain.dto.location.LocationReadDto;
import org.example.domain.entity.Location;
import org.mapstruct.*;

import java.util.Set;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING)
public interface LocationMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Location toEntity(LocationCreateUpdateDto dto);
    
    LocationReadDto toReadDto(Location location);
    
    Set<LocationReadDto> toReadDtoSet(Set<Location> locations);
    
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Location partialUpdate(LocationCreateUpdateDto dto, @MappingTarget Location location);
}

