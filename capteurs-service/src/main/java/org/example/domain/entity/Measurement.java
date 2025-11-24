package org.example.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.Instant;

@Entity
@Table(name = "measurements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Measurement implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sensor_id", nullable = false)
    private Sensor sensor;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "container_id", nullable = false)
    private Container container;
    
    @Column(nullable = false)
    private Double fillLevel; // Niveau de remplissage en litres
    
    @Column(nullable = false)
    private Double fillPercentage; // Pourcentage de remplissage (0-100)
    
    @Column(nullable = false)
    private Double temperature; // Température en Celsius (optionnel pour certains types)
    
    @Column(name = "measurement_timestamp", nullable = false)
    private Instant measurementTimestamp;
    
    @Column(name = "created_at")
    private Instant createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        if (measurementTimestamp == null) {
            measurementTimestamp = Instant.now();
        }
    }
}

