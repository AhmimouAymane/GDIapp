package org.example.domain.dto.location;

import java.io.Serializable;
import java.time.Instant;

public class LocationReadDto implements Serializable {
    private final Long id;
    private final Double latitude;
    private final Double longitude;
    private final String address;
    private final String city;
    private final String postalCode;
    private final Instant createdAt;
    private final Instant updatedAt;

    public LocationReadDto(Long id, Double latitude, Double longitude, String address, 
                          String city, String postalCode, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.latitude = latitude;
        this.longitude = longitude;
        this.address = address;
        this.city = city;
        this.postalCode = postalCode;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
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

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}

