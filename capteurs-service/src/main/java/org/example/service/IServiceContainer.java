package org.example.service;

import org.example.domain.dto.container.ContainerCreateUpdateDto;
import org.example.domain.dto.container.ContainerReadDto;

import java.util.List;

public interface IServiceContainer {
    ContainerReadDto createContainer(ContainerCreateUpdateDto dto);
    ContainerReadDto getContainerById(Long id);
    List<ContainerReadDto> getAllContainers();
    ContainerReadDto updateContainer(Long id, ContainerCreateUpdateDto dto);
    void deleteContainer(Long id);
    List<ContainerReadDto> getContainersByType(String containerType);
    List<ContainerReadDto> getFullContainers();
    List<ContainerReadDto> getContainersByLocation(Long locationId);
}

