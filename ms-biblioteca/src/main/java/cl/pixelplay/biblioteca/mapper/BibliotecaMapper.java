package cl.pixelplay.biblioteca.mapper;

import cl.pixelplay.biblioteca.dto.BibliotecaDTO;
import cl.pixelplay.biblioteca.entity.Biblioteca;

public class BibliotecaMapper {

    public static BibliotecaDTO toDTO(Biblioteca entity) {
        BibliotecaDTO dto = new BibliotecaDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        return dto;
    }

    public static Biblioteca toEntity(BibliotecaDTO dto) {
        Biblioteca entity = new Biblioteca();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        return entity;
    }
}
