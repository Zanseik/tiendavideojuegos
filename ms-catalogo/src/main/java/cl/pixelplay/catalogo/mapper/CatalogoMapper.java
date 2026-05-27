package cl.pixelplay.catalogo.mapper;

import cl.pixelplay.catalogo.dto.CatalogoDTO;
import cl.pixelplay.catalogo.entity.Catalogo;

public class CatalogoMapper {

    public static CatalogoDTO toDTO(Catalogo entity) {
        CatalogoDTO dto = new CatalogoDTO();

        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setDescripcion(entity.getDescripcion());
        dto.setCategoriaId(entity.getCategoriaId());
        dto.setJuegoId(entity.getJuegoId());

        return dto;
    }

    public static Catalogo toEntity(CatalogoDTO dto) {
        Catalogo entity = new Catalogo();

        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setDescripcion(dto.getDescripcion());
        entity.setCategoriaId(dto.getCategoriaId());
        entity.setJuegoId(dto.getJuegoId());

        return entity;
    }
}
