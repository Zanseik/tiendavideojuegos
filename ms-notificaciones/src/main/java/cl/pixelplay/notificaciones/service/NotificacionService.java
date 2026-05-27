package cl.pixelplay.notificaciones.service;

import cl.pixelplay.notificaciones.dto.NotificacionDTO;
import java.util.List;

public interface NotificacionService {
    List<NotificacionDTO> listar();
    NotificacionDTO buscarPorId(Long id);
    NotificacionDTO guardar(NotificacionDTO dto);
    void eliminar(Long id);
}
