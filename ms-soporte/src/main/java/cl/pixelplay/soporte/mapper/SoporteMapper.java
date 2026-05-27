package cl.pixelplay.soporte.mapper;

import cl.pixelplay.soporte.dto.SoporteDTO;
import cl.pixelplay.soporte.entity.Soporte; // CORREGIDO: 'S' mayúscula
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SoporteMapper { // CORREGIDO: 'S' mayúscula

    SoporteDTO toDto(Soporte entity); // CORREGIDO: 'S' mayúscula
    
    Soporte toEntity(SoporteDTO dto); // CORREGIDO: 'S' mayúscula
    
    List<SoporteDTO> toDtoList(List<Soporte> entityList); // CORREGIDO: 'S' mayúscula
}