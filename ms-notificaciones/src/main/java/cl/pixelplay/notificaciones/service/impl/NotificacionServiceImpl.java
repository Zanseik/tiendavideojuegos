package cl.pixelplay.notificaciones.service.impl;

import cl.pixelplay.notificaciones.dto.NotificacionDTO;
import cl.pixelplay.notificaciones.entity.Notificacion;
import cl.pixelplay.notificaciones.mapper.NotificacionMapper;
import cl.pixelplay.notificaciones.repository.NotificacionRepository;
import cl.pixelplay.notificaciones.service.NotificacionService;
import cl.pixelplay.notificaciones.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificacionServiceImpl implements NotificacionService {
    private final NotificacionRepository repository;
    public NotificacionServiceImpl(NotificacionRepository repository) {
        this.repository = repository;
    }
    public List<NotificacionDTO> listar() {
        return repository.findAll().stream().map(NotificacionMapper::toDTO).collect(Collectors.toList());
    }
    public NotificacionDTO buscarPorId(Long id) {
        Notificacion entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Notificacion no encontrado"));
        return NotificacionMapper.toDTO(entity);
    }
    public NotificacionDTO guardar(NotificacionDTO dto) {
        return NotificacionMapper.toDTO(repository.save(NotificacionMapper.toEntity(dto)));
    }
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
