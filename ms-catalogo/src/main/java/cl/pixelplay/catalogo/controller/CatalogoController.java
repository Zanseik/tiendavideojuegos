package cl.pixelplay.catalogo.controller;

import cl.pixelplay.catalogo.dto.CatalogoDTO;
import cl.pixelplay.catalogo.service.CatalogoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/catalogo")
public class CatalogoController {
    private final CatalogoService service;
    public CatalogoController(CatalogoService service) {
        this.service = service;
    }
    @GetMapping
    public List<CatalogoDTO> listar() {
        return service.listar();
    }
    @GetMapping("/{id}")
    public CatalogoDTO buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
    @PostMapping
    public CatalogoDTO guardar(@RequestBody CatalogoDTO dto) {
        return service.guardar(dto);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
