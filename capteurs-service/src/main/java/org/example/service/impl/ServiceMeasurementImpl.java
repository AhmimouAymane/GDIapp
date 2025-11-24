package org.example.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.example.domain.dto.measurement.MeasurementCreateUpdateDto;
import org.example.domain.dto.measurement.MeasurementReadDto;
import org.example.domain.entity.Container;
import org.example.domain.entity.Measurement;
import org.example.domain.entity.Sensor;
import org.example.mapper.MeasurementMapper;
import org.example.repository.ContainerRepository;
import org.example.repository.MeasurementRepository;
import org.example.repository.SensorRepository;
import org.example.service.IServiceMeasurement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ServiceMeasurementImpl implements IServiceMeasurement {
    
    private final MeasurementRepository measurementRepository;
    private final SensorRepository sensorRepository;
    private final ContainerRepository containerRepository;
    private final MeasurementMapper measurementMapper;
    
    @Autowired
    public ServiceMeasurementImpl(MeasurementRepository measurementRepository,
                                  SensorRepository sensorRepository,
                                  ContainerRepository containerRepository,
                                  MeasurementMapper measurementMapper) {
        this.measurementRepository = measurementRepository;
        this.sensorRepository = sensorRepository;
        this.containerRepository = containerRepository;
        this.measurementMapper = measurementMapper;
    }
    
    @Override
    public MeasurementReadDto createMeasurement(MeasurementCreateUpdateDto dto) {
        Measurement measurement = measurementMapper.toEntity(dto);
        
        // Récupérer le sensor
        Sensor sensor = sensorRepository.findById(dto.getSensorId())
                .orElseThrow(() -> new EntityNotFoundException("Sensor not found: " + dto.getSensorId()));
        measurement.setSensor(sensor);
        
        // Récupérer le container
        Container container = containerRepository.findById(dto.getContainerId())
                .orElseThrow(() -> new EntityNotFoundException("Container not found: " + dto.getContainerId()));
        measurement.setContainer(container);
        
        // Mettre à jour le niveau du container
        container.setCurrentLevel(dto.getFillLevel());
        containerRepository.save(container);
        
        Measurement savedMeasurement = measurementRepository.save(measurement);
        return measurementMapper.toReadDto(savedMeasurement);
    }
    
    @Override
    @Transactional(readOnly = true)
    public MeasurementReadDto getMeasurementById(Long id) {
        Measurement measurement = measurementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Measurement not found: " + id));
        return measurementMapper.toReadDto(measurement);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<MeasurementReadDto> getAllMeasurements() {
        return measurementRepository.findAll().stream()
                .map(measurementMapper::toReadDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public MeasurementReadDto updateMeasurement(Long id, MeasurementCreateUpdateDto dto) {
        Measurement existingMeasurement = measurementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Measurement not found: " + id));
        
        measurementMapper.partialUpdate(dto, existingMeasurement);
        
        // Mettre à jour le sensor si nécessaire
        if (dto.getSensorId() != null) {
            Sensor sensor = sensorRepository.findById(dto.getSensorId())
                    .orElseThrow(() -> new EntityNotFoundException("Sensor not found: " + dto.getSensorId()));
            existingMeasurement.setSensor(sensor);
        }
        
        // Mettre à jour le container si nécessaire
        if (dto.getContainerId() != null) {
            Container container = containerRepository.findById(dto.getContainerId())
                    .orElseThrow(() -> new EntityNotFoundException("Container not found: " + dto.getContainerId()));
            existingMeasurement.setContainer(container);
            
            // Mettre à jour le niveau du container
            container.setCurrentLevel(dto.getFillLevel());
            containerRepository.save(container);
        }
        
        Measurement updatedMeasurement = measurementRepository.save(existingMeasurement);
        return measurementMapper.toReadDto(updatedMeasurement);
    }
    
    @Override
    public void deleteMeasurement(Long id) {
        if (measurementRepository.existsById(id)) {
            measurementRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Measurement not found: " + id);
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<MeasurementReadDto> getMeasurementsBySensor(Long sensorId) {
        return measurementRepository.findBySensorId(sensorId).stream()
                .map(measurementMapper::toReadDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<MeasurementReadDto> getMeasurementsByContainer(Long containerId) {
        return measurementRepository.findByContainerId(containerId).stream()
                .map(measurementMapper::toReadDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<MeasurementReadDto> getMeasurementsByDateRange(Instant start, Instant end) {
        return measurementRepository.findByMeasurementTimestampBetween(start, end).stream()
                .map(measurementMapper::toReadDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public MeasurementReadDto getLatestMeasurementByContainer(Long containerId) {
        List<Measurement> measurements = measurementRepository.findLatestByContainerId(containerId);
        if (measurements.isEmpty()) {
            throw new EntityNotFoundException("No measurements found for container: " + containerId);
        }
        return measurementMapper.toReadDto(measurements.get(0));
    }
    
    @Override
    @Transactional(readOnly = true)
    public MeasurementReadDto getLatestMeasurementBySensor(Long sensorId) {
        List<Measurement> measurements = measurementRepository.findLatestBySensorId(sensorId);
        if (measurements.isEmpty()) {
            throw new EntityNotFoundException("No measurements found for sensor: " + sensorId);
        }
        return measurementMapper.toReadDto(measurements.get(0));
    }
}

