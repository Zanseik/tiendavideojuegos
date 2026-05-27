package cl.pixelplay.promociones.mapper;

import cl.pixelplay.promociones.dto.PromocionDTO;
import cl.pixelplay.promociones.entity.Promocion;

public class PromocionMapper {

    public static PromocionDTO toDTO(Promocion entity) {
        PromocionDTO dto = new PromocionDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        return dto;
    }

    public static Promocion toEntity(PromocionDTO dto) {
        Promocion entity = new Promocion();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        return entity;
    }
}
