package org.example.domain.dto.container;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

public class ContainerCreateUpdateDto implements Serializable {
    @NotBlank(message = "Le code du conteneur est obligatoire")
    @Size(max = 50)
    private final String containerCode;
    
    @NotNull(message = "La capacité est obligatoire")
    @Positive(message = "La capacité doit être positive")
    private final Double capacity;
    
    @NotNull(message = "Le niveau actuel est obligatoire")
    private final Double currentLevel;
    
    @NotBlank(message = "Le type de conteneur est obligatoire")
    @Size(max = 50)
    private final String containerType;
    
    @NotNull(message = "L'ID de la localisation est obligatoire")
    private final Long locationId;

    public ContainerCreateUpdateDto(String containerCode, Double capacity, Double currentLevel,
                                   String containerType, Long locationId) {
        this.containerCode = containerCode;
        this.capacity = capacity;
        this.currentLevel = currentLevel;
        this.containerType = containerType;
        this.locationId = locationId;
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

    public Long getLocationId() {
        return locationId;
    }
}

