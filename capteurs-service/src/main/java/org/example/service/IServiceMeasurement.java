package org.example.service;

import org.example.domain.dto.measurement.MeasurementCreateUpdateDto;
import org.example.domain.dto.measurement.MeasurementReadDto;

import java.time.Instant;
import java.util.List;

public interface IServiceMeasurement {
    MeasurementReadDto createMeasurement(MeasurementCreateUpdateDto dto);
    MeasurementReadDto getMeasurementById(Long id);
    List<MeasurementReadDto> getAllMeasurements();
    MeasurementReadDto updateMeasurement(Long id, MeasurementCreateUpdateDto dto);
    void deleteMeasurement(Long id);
    List<MeasurementReadDto> getMeasurementsBySensor(Long sensorId);
    List<MeasurementReadDto> getMeasurementsByContainer(Long containerId);
    List<MeasurementReadDto> getMeasurementsByDateRange(Instant start, Instant end);
    MeasurementReadDto getLatestMeasurementByContainer(Long containerId);
    MeasurementReadDto getLatestMeasurementBySensor(Long sensorId);
}

