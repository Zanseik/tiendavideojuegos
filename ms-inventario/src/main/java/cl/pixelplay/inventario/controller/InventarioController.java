package cl.pixelplay.inventario.controller;

import cl.pixelplay.inventario.dto.InventarioDTO;
import cl.pixelplay.inventario.service.InventarioService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/inventario")
public class InventarioController {
    private final InventarioService service;
    public InventarioController(InventarioService service) {
        this.service = service;
    }
    @GetMapping
    public List<InventarioDTO> listar() {
        return service.listar();
    }
    @GetMapping("/{id}")
    public InventarioDTO buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
    @PostMapping
    public InventarioDTO guardar(@RequestBody InventarioDTO dto) {
        return service.guardar(dto);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
