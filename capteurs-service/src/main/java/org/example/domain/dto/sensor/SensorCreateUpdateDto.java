package org.example.domain.dto.sensor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

public class SensorCreateUpdateDto implements Serializable {
    @NotBlank(message = "Le code du capteur est obligatoire")
    @Size(max = 50)
    private final String sensorCode;
    
    @NotBlank(message = "Le type de capteur est obligatoire")
    @Size(max = 50)
    private final String sensorType;
    
    private final Boolean isActive;
    
    @Size(max = 100)
    private final String manufacturer;
    
    @Size(max = 50)
    private final String model;
    
    private final Integer batteryLevel;
    
    private final Long containerId;

    public SensorCreateUpdateDto(String sensorCode, String sensorType, Boolean isActive,
                                String manufacturer, String model, Integer batteryLevel,
                                Long containerId) {
        this.sensorCode = sensorCode;
        this.sensorType = sensorType;
        this.isActive = isActive;
        this.manufacturer = manufacturer;
        this.model = model;
        this.batteryLevel = batteryLevel;
        this.containerId = containerId;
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

    public Long getContainerId() {
        return containerId;
    }
}

