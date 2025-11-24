package org.example.domain.dto.location;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

public class LocationCreateUpdateDto implements Serializable {
    @NotNull(message = "La latitude est obligatoire")
    private final Double latitude;
    
    @NotNull(message = "La longitude est obligatoire")
    private final Double longitude;
    
    @Size(max = 200)
    private final String address;
    
    @Size(max = 100)
    private final String city;
    
    @Size(max = 10)
    private final String postalCode;

    public LocationCreateUpdateDto(Double latitude, Double longitude, String address, 
                                   String city, String postalCode) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.address = address;
        this.city = city;
        this.postalCode = postalCode;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public String getAddress() {
        return address;
    }

    public String getCity() {
        return city;
    }

    public String getPostalCode() {
        return postalCode;
    }
}

