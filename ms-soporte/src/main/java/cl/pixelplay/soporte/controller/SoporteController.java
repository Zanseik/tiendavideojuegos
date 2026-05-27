package cl.pixelplay.soporte.controller;

import cl.pixelplay.soporte.dto.SoporteDTO;
import cl.pixelplay.soporte.service.SoporteService;
import lombok.extern.slf4j.Slf4j; // <-- 1. Importación para los logs profesionales
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/soporte")
@Slf4j // <-- 2. Habilita los logs en este controlador
public class SoporteController {
    
    // ¡CORREGIDO!: SoporteService ahora empieza con S mayúscula
    private final SoporteService service; 
    
    // ¡CORREGIDO!: SoporteService ahora empieza con S mayúscula
    public SoporteController(SoporteService service) { 
        this.service = service;
    }
    
    @GetMapping
    public List<SoporteDTO> listar() {
        log.info("[ms-soporte] Listando todos los tickets de soporte"); // Log agregado
        return service.listar();
    }
    
    @GetMapping("/{id}")
    public SoporteDTO buscar(@PathVariable Long id) {
        log.info("[ms-soporte] Buscando ticket de soporte con ID: {}", id); // Log agregado
        return service.buscarPorId(id);
    }
    
    @PostMapping
    public SoporteDTO guardar(@RequestBody SoporteDTO dto) {
        log.info("[ms-soporte] Guardando nuevo ticket de soporte"); // Log agregado
        return service.guardar(dto);
    }
    
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        log.info("[ms-soporte] Eliminando ticket de soporte con ID: {}", id); // Log agregado
        service.eliminar(id);
    }
}