package cl.pixelplay.resenas.controller;

import cl.pixelplay.resenas.dto.ResenaDTO;
import cl.pixelplay.resenas.service.ResenaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/resenas")
public class ResenaController {
    
    private final ResenaService service;

    public ResenaController(ResenaService service) {
        this.service = service;
    }
    @GetMapping
    public List<ResenaDTO> listar() {
        return service.listar();
    }
    @GetMapping("/{id}")
    public ResenaDTO buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
    @PostMapping
    public ResenaDTO guardar(@RequestBody ResenaDTO dto) {
        return service.guardar(dto);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
