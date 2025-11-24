package org.example.mapper;

import org.example.domain.dto.sensor.SensorCreateUpdateDto;
import org.example.domain.dto.sensor.SensorReadDto;
import org.example.domain.entity.Sensor;
import org.mapstruct.*;

import java.util.Set;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = {ContainerMapper.class})
public interface SensorMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "container", ignore = true)
    Sensor toEntity(SensorCreateUpdateDto dto);
    
    @Mapping(target = "container", source = "container")
    SensorReadDto toReadDto(Sensor sensor);
    
    Set<SensorReadDto> toReadDtoSet(Set<Sensor> sensors);
    
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "container", ignore = true)
    Sensor partialUpdate(SensorCreateUpdateDto dto, @MappingTarget Sensor sensor);
}

