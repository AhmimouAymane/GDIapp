package org.example.domain.dto.measurement;

import org.example.domain.dto.container.ContainerReadDto;
import org.example.domain.dto.sensor.SensorReadDto;
import java.io.Serializable;
import java.time.Instant;

public class MeasurementReadDto implements Serializable {
    private final Long id;
    private final SensorReadDto sensor;
    private final ContainerReadDto container;
    private final Double fillLevel;
    private final Double fillPercentage;
    private final Double temperature;
    private final Instant measurementTimestamp;
    private final Instant createdAt;

    public MeasurementReadDto(Long id, SensorReadDto sensor, ContainerReadDto container,
                             Double fillLevel, Double fillPercentage, Double temperature,
                             Instant measurementTimestamp, Instant createdAt) {
        this.id = id;
        this.sensor = sensor;
        this.container = container;
        this.fillLevel = fillLevel;
        this.fillPercentage = fillPercentage;
        this.temperature = temperature;
        this.measurementTimestamp = measurementTimestamp;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public SensorReadDto getSensor() {
        return sensor;
    }

    public ContainerReadDto getContainer() {
        return container;
    }

    public Double getFillLevel() {
        return fillLevel;
    }

    public Double getFillPercentage() {
        return fillPercentage;
    }

    public Double getTemperature() {
        return temperature;
    }

    public Instant getMeasurementTimestamp() {
        return measurementTimestamp;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}

