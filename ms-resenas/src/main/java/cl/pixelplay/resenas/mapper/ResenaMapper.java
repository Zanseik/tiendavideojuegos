package cl.pixelplay.resenas.mapper;

import cl.pixelplay.resenas.dto.ResenaDTO;
import cl.pixelplay.resenas.entity.Resena;

public class ResenaMapper {

    public static ResenaDTO toDTO(Resena entity) {
        ResenaDTO dto = new ResenaDTO();

        dto.setId(entity.getId());
        dto.setUsuarioId(entity.getUsuarioId());
        dto.setJuegoId(entity.getJuegoId());
        dto.setPuntuacion(entity.getPuntuacion());
        dto.setComentario(entity.getComentario());

        return dto;
    }

    public static Resena toEntity(ResenaDTO dto) {
        Resena entity = new Resena();

        entity.setId(dto.getId());
        entity.setUsuarioId(dto.getUsuarioId());
        entity.setJuegoId(dto.getJuegoId());
        entity.setPuntuacion(dto.getPuntuacion());
        entity.setComentario(dto.getComentario());

        return entity;
    }
}
