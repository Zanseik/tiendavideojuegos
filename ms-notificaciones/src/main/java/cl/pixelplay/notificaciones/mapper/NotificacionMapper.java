package cl.pixelplay.notificaciones.mapper;

import cl.pixelplay.notificaciones.dto.NotificacionDTO;
import cl.pixelplay.notificaciones.entity.Notificacion;

public class NotificacionMapper {

    public static NotificacionDTO toDTO(Notificacion entity) {
        NotificacionDTO dto = new NotificacionDTO();

        dto.setId(entity.getId());
        dto.setUsuarioId(entity.getUsuarioId());
        dto.setTitulo(entity.getTitulo());
        dto.setMensaje(entity.getMensaje());
        dto.setLeido(entity.getLeido());

        return dto;
    }

    public static Notificacion toEntity(NotificacionDTO dto) {
        Notificacion entity = new Notificacion();

        entity.setId(dto.getId());
        entity.setUsuarioId(dto.getUsuarioId());
        entity.setTitulo(dto.getTitulo());
        entity.setMensaje(dto.getMensaje());
        entity.setLeido(dto.getLeido());

        return entity;
    }
}
