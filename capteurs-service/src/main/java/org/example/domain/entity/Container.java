package org.example.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.Instant;

@Entity
@Table(name = "containers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Container implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String containerCode;
    
    @Column(nullable = false)
    private Double capacity; // Capacité en litres
    
    @Column(nullable = false)
    private Double currentLevel; // Niveau actuel en litres (0 à capacity)
    
    @Column(length = 50)
    private String containerType; // Type de déchet : ORGANIC, RECYCLABLE, GENERAL, etc.
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;
    
    @Column(name = "created_at")
    private Instant createdAt;
    
    @Column(name = "updated_at")
    private Instant updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
    
    public Double getFillPercentage() {
        if (capacity == null || capacity == 0) {
            return 0.0;
        }
        return (currentLevel / capacity) * 100;
    }
    
    public Boolean isFull() {
        return getFillPercentage() >= 90.0; // Considéré plein à 90%
    }
}

