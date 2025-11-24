package org.example.domain.dto.container;

import org.example.domain.dto.location.LocationReadDto;
import java.io.Serializable;
import java.time.Instant;

public class ContainerReadDto implements Serializable {
    private final Long id;
    private final String containerCode;
    private final Double capacity;
    private final Double currentLevel;
    private final String containerType;
    private final LocationReadDto location;
    private final Double fillPercentage;
    private final Boolean isFull;
    private final Instant createdAt;
    private final Instant updatedAt;

    public ContainerReadDto(Long id, String containerCode, Double capacity, Double currentLevel,
                           String containerType, LocationReadDto location, Double fillPercentage,
                           Boolean isFull, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.containerCode = containerCode;
        this.capacity = capacity;
        this.currentLevel = currentLevel;
        this.containerType = containerType;
        this.location = location;
        this.fillPercentage = fillPercentage;
        this.isFull = isFull;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getContainerCode() {
        return containerCode;
    }

    public Double getCapacity() {
        return capacity;
    }

    public Double getCurrentLevel() {
        return currentLevel;
    }

    public String getContainerType() {
        return containerType;
    }

    public LocationReadDto getLocation() {
        return location;
    }

    public Double getFillPercentage() {
        return fillPercentage;
    }

    public Boolean getIsFull() {
        return isFull;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}

