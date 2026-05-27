package cl.pixelplay.usuarios.controller;

import cl.pixelplay.usuarios.dto.UsuarioDTO;
import cl.pixelplay.usuarios.service.UsuarioService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService service;
    public UsuarioController(UsuarioService service) {
        this.service = service;
    }
    @GetMapping
    public List<UsuarioDTO> listar() {
        return service.listar();
    }
    @GetMapping("/{id}")
    public UsuarioDTO buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
    @PostMapping
    public UsuarioDTO guardar(@RequestBody UsuarioDTO dto) {
        return service.guardar(dto);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
