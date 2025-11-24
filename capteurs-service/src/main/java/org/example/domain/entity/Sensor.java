package org.example.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.Instant;

@Entity
@Table(name = "sensors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Sensor implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String sensorCode;
    
    @Column(nullable = false, length = 50)
    private String sensorType; // ULTRASONIC, WEIGHT, INFRARED, etc.
    
    @Column(nullable = false)
    private Boolean isActive;
    
    @Column(length = 100)
    private String manufacturer;
    
    @Column(length = 50)
    private String model;
    
    @Column(name = "battery_level")
    private Integer batteryLevel; // Pourcentage de batterie (0-100)
    
    @Column(name = "last_maintenance_date")
    private Instant lastMaintenanceDate;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "container_id")
    private Container container;
    
    @Column(name = "created_at")
    private Instant createdAt;
    
    @Column(name = "updated_at")
    private Instant updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
        if (isActive == null) {
            isActive = true;
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}

