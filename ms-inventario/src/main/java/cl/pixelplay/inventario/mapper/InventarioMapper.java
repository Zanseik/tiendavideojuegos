package cl.pixelplay.inventario.mapper;

import cl.pixelplay.inventario.dto.InventarioDTO;
import cl.pixelplay.inventario.entity.Inventario;

public class InventarioMapper {

    public static InventarioDTO toDTO(Inventario entity) {
        InventarioDTO dto = new InventarioDTO();

        dto.setId(entity.getId());
        dto.setJuegoId(entity.getJuegoId());
        dto.setStock(entity.getStock());
        dto.setUbicacion(entity.getUbicacion());
        dto.setEstado(entity.getEstado());

        return dto;
    }

    public static Inventario toEntity(InventarioDTO dto) {
        Inventario entity = new Inventario();

        entity.setId(dto.getId());
        entity.setJuegoId(dto.getJuegoId());
        entity.setStock(dto.getStock());
        entity.setUbicacion(dto.getUbicacion());
        entity.setEstado(dto.getEstado());

        return entity;
    }
}
