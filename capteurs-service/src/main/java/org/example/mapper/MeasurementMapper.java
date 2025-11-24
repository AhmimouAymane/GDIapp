package org.example.mapper;

import org.example.domain.dto.measurement.MeasurementCreateUpdateDto;
import org.example.domain.dto.measurement.MeasurementReadDto;
import org.example.domain.entity.Measurement;
import org.mapstruct.*;

import java.util.Set;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = {SensorMapper.class, ContainerMapper.class})
public interface MeasurementMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "sensor", ignore = true)
    @Mapping(target = "container", ignore = true)
    Measurement toEntity(MeasurementCreateUpdateDto dto);
    
    @Mapping(target = "sensor", source = "sensor")
    @Mapping(target = "container", source = "container")
    MeasurementReadDto toReadDto(Measurement measurement);
    
    Set<MeasurementReadDto> toReadDtoSet(Set<Measurement> measurements);
    
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "sensor", ignore = true)
    @Mapping(target = "container", ignore = true)
    Measurement partialUpdate(MeasurementCreateUpdateDto dto, @MappingTarget Measurement measurement);
}

