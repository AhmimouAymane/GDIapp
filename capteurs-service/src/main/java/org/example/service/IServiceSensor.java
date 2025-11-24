package org.example.service;

import org.example.domain.dto.sensor.SensorCreateUpdateDto;
import org.example.domain.dto.sensor.SensorReadDto;

import java.util.List;

public interface IServiceSensor {
    SensorReadDto createSensor(SensorCreateUpdateDto dto);
    SensorReadDto getSensorById(Long id);
    List<SensorReadDto> getAllSensors();
    SensorReadDto updateSensor(Long id, SensorCreateUpdateDto dto);
    void deleteSensor(Long id);
    List<SensorReadDto> getSensorsByType(String sensorType);
    List<SensorReadDto> getActiveSensors();
    List<SensorReadDto> getSensorsByContainer(Long containerId);
}

