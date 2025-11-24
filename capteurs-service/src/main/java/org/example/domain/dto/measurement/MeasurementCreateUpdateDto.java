package org.example.domain.dto.measurement;

import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.Instant;

public class MeasurementCreateUpdateDto implements Serializable {
    @NotNull(message = "L'ID du capteur est obligatoire")
    private final Long sensorId;
    
    @NotNull(message = "L'ID du conteneur est obligatoire")
    private final Long containerId;
    
    @NotNull(message = "Le niveau de remplissage est obligatoire")
    private final Double fillLevel;
    
    @NotNull(message = "Le pourcentage de remplissage est obligatoire")
    private final Double fillPercentage;
    
    @NotNull(message = "La température est obligatoire")
    private final Double temperature;
    
    private final Instant measurementTimestamp;

    public MeasurementCreateUpdateDto(Long sensorId, Long containerId, Double fillLevel,
                                      Double fillPercentage, Double temperature,
                                      Instant measurementTimestamp) {
        this.sensorId = sensorId;
        this.containerId = containerId;
        this.fillLevel = fillLevel;
        this.fillPercentage = fillPercentage;
        this.temperature = temperature;
        this.measurementTimestamp = measurementTimestamp;
    }

    public Long getSensorId() {
        return sensorId;
    }

    public Long getContainerId() {
        return containerId;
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
}

