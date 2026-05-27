package cl.pixelplay.notificaciones.controller;

import cl.pixelplay.notificaciones.dto.NotificacionDTO;
import cl.pixelplay.notificaciones.service.NotificacionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/notificaciones")
public class NotificacionController {
    private final NotificacionService service;
    public NotificacionController(NotificacionService service) {
        this.service = service;
    }
    @GetMapping
    public List<NotificacionDTO> listar() {
        return service.listar();
    }
    @GetMapping("/{id}")
    public NotificacionDTO buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
    @PostMapping
    public NotificacionDTO guardar(@RequestBody NotificacionDTO dto) {
        return service.guardar(dto);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
