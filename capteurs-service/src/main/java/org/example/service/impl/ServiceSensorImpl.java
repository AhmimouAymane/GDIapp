package org.example.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.example.domain.dto.sensor.SensorCreateUpdateDto;
import org.example.domain.dto.sensor.SensorReadDto;
import org.example.domain.entity.Container;
import org.example.domain.entity.Sensor;
import org.example.mapper.SensorMapper;
import org.example.repository.ContainerRepository;
import org.example.repository.SensorRepository;
import org.example.service.IServiceSensor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ServiceSensorImpl implements IServiceSensor {
    
    private final SensorRepository sensorRepository;
    private final ContainerRepository containerRepository;
    private final SensorMapper sensorMapper;
    
    @Autowired
    public ServiceSensorImpl(SensorRepository sensorRepository,
                             ContainerRepository containerRepository,
                             SensorMapper sensorMapper) {
        this.sensorRepository = sensorRepository;
        this.containerRepository = containerRepository;
        this.sensorMapper = sensorMapper;
    }
    
    @Override
    public SensorReadDto createSensor(SensorCreateUpdateDto dto) {
        Sensor sensor = sensorMapper.toEntity(dto);
        
        // Récupérer le container si fourni
        if (dto.getContainerId() != null) {
            Container container = containerRepository.findById(dto.getContainerId())
                    .orElseThrow(() -> new EntityNotFoundException("Container not found: " + dto.getContainerId()));
            sensor.setContainer(container);
        }
        
        Sensor savedSensor = sensorRepository.save(sensor);
        return sensorMapper.toReadDto(savedSensor);
    }
    
    @Override
    @Transactional(readOnly = true)
    public SensorReadDto getSensorById(Long id) {
        Sensor sensor = sensorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sensor not found: " + id));
        return sensorMapper.toReadDto(sensor);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SensorReadDto> getAllSensors() {
        return sensorRepository.findAll().stream()
                .map(sensorMapper::toReadDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public SensorReadDto updateSensor(Long id, SensorCreateUpdateDto dto) {
        Sensor existingSensor = sensorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sensor not found: " + id));
        
        sensorMapper.partialUpdate(dto, existingSensor);
        
        // Mettre à jour le container si nécessaire
        if (dto.getContainerId() != null) {
            Container container = containerRepository.findById(dto.getContainerId())
                    .orElseThrow(() -> new EntityNotFoundException("Container not found: " + dto.getContainerId()));
            existingSensor.setContainer(container);
        }
        
        Sensor updatedSensor = sensorRepository.save(existingSensor);
        return sensorMapper.toReadDto(updatedSensor);
    }
    
    @Override
    public void deleteSensor(Long id) {
        if (sensorRepository.existsById(id)) {
            sensorRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Sensor not found: " + id);
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SensorReadDto> getSensorsByType(String sensorType) {
        return sensorRepository.findBySensorType(sensorType).stream()
                .map(sensorMapper::toReadDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SensorReadDto> getActiveSensors() {
        return sensorRepository.findByIsActive(true).stream()
                .map(sensorMapper::toReadDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SensorReadDto> getSensorsByContainer(Long containerId) {
        return sensorRepository.findByContainerId(containerId).stream()
                .map(sensorMapper::toReadDto)
                .collect(Collectors.toList());
    }
}

