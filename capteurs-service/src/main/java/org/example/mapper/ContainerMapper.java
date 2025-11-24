package org.example.mapper;

import org.example.domain.dto.container.ContainerCreateUpdateDto;
import org.example.domain.dto.container.ContainerReadDto;
import org.example.domain.dto.location.LocationReadDto;
import org.example.domain.entity.Container;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Set;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = {LocationMapper.class})
public abstract class ContainerMapper {
    
    @Autowired
    protected LocationMapper locationMapper;
    
    public Container toEntity(ContainerCreateUpdateDto dto) {
        if (dto == null) {
            return null;
        }
        
        Container container = new Container();
        container.setContainerCode(dto.getContainerCode());
        container.setCapacity(dto.getCapacity());
        container.setCurrentLevel(dto.getCurrentLevel());
        container.setContainerType(dto.getContainerType());
        // location sera définie dans le service
        // id, createdAt, updatedAt seront gérés par JPA
        
        return container;
    }
    
    public ContainerReadDto toReadDto(Container container) {
        if (container == null) {
            return null;
        }
        
        // Mapper la location
        LocationReadDto locationDto = null;
        if (container.getLocation() != null) {
            locationDto = locationMapper.toReadDto(container.getLocation());
        }
        
        // Calculer les champs dérivés
        Double fillPercentage = container.getFillPercentage();
        Boolean isFull = container.isFull();
        
        // Créer le DTO avec tous les champs
        return new ContainerReadDto(
            container.getId(),
            container.getContainerCode(),
            container.getCapacity(),
            container.getCurrentLevel(),
            container.getContainerType(),
            locationDto,
            fillPercentage,
            isFull,
            container.getCreatedAt(),
            container.getUpdatedAt()
        );
    }
    
    public Set<ContainerReadDto> toReadDtoSet(Set<Container> containers) {
        if (containers == null) {
            return null;
        }
        return containers.stream()
                .map(this::toReadDto)
                .collect(java.util.stream.Collectors.toSet());
    }
    
    public Container partialUpdate(ContainerCreateUpdateDto dto, Container container) {
        if (dto == null || container == null) {
            return container;
        }
        
        // Mise à jour partielle : ne mettre à jour que les champs non null
        if (dto.getContainerCode() != null) {
            container.setContainerCode(dto.getContainerCode());
        }
        if (dto.getCapacity() != null) {
            container.setCapacity(dto.getCapacity());
        }
        if (dto.getCurrentLevel() != null) {
            container.setCurrentLevel(dto.getCurrentLevel());
        }
        if (dto.getContainerType() != null) {
            container.setContainerType(dto.getContainerType());
        }
        // location sera gérée dans le service
        // id, createdAt, updatedAt ne sont pas modifiés
        
        return container;
    }
}

