package cl.pixelplay.biblioteca.controller;

import cl.pixelplay.biblioteca.dto.BibliotecaDTO;
import cl.pixelplay.biblioteca.service.BibliotecaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/biblioteca")
public class BibliotecaController {
    private final BibliotecaService service;
    public BibliotecaController(BibliotecaService service) {
        this.service = service;
    }
    @GetMapping
    public List<BibliotecaDTO> listar() {
        return service.listar();
    }
    @GetMapping("/{id}")
    public BibliotecaDTO buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
    @PostMapping
    public BibliotecaDTO guardar(@RequestBody BibliotecaDTO dto) {
        return service.guardar(dto);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
