package org.example.repository;

import org.example.domain.entity.Measurement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface MeasurementRepository extends JpaRepository<Measurement, Long> {
    List<Measurement> findBySensorId(Long sensorId);
    
    List<Measurement> findByContainerId(Long containerId);
    
    List<Measurement> findByMeasurementTimestampBetween(Instant start, Instant end);
    
    @Query("SELECT m FROM Measurement m WHERE m.container.id = :containerId ORDER BY m.measurementTimestamp DESC")
    List<Measurement> findLatestByContainerId(@Param("containerId") Long containerId);
    
    @Query("SELECT m FROM Measurement m WHERE m.sensor.id = :sensorId ORDER BY m.measurementTimestamp DESC")
    List<Measurement> findLatestBySensorId(@Param("sensorId") Long sensorId);
}

