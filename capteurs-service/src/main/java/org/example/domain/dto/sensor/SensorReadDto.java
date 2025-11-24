package org.example.domain.dto.sensor;

import org.example.domain.dto.container.ContainerReadDto;
import java.io.Serializable;
import java.time.Instant;

public class SensorReadDto implements Serializable {
    private final Long id;
    private final String sensorCode;
    private final String sensorType;
    private final Boolean isActive;
    private final String manufacturer;
    private final String model;
    private final Integer batteryLevel;
    private final Instant lastMaintenanceDate;
    private final ContainerReadDto container;
    private final Instant createdAt;
    private final Instant updatedAt;

    public SensorReadDto(Long id, String sensorCode, String sensorType, Boolean isActive,
                        String manufacturer, String model, Integer batteryLevel,
                        Instant lastMaintenanceDate, ContainerReadDto container,
                        Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.sensorCode = sensorCode;
        this.sensorType = sensorType;
        this.isActive = isActive;
        this.manufacturer = manufacturer;
        this.model = model;
        this.batteryLevel = batteryLevel;
        this.lastMaintenanceDate = lastMaintenanceDate;
        this.container = container;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getSensorCode() {
        return sensorCode;
    }

    public String getSensorType() {
        return sensorType;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public Integer getBatteryLevel() {
        return batteryLevel;
    }

    public Instant getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }

    public ContainerReadDto getContainer() {
        return container;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}

