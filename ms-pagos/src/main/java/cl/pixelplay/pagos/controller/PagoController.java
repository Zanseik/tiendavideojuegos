package cl.pixelplay.pagos.controller;

import cl.pixelplay.pagos.dto.PagoDTO;
import cl.pixelplay.pagos.service.PagoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pagos")
public class PagoController {
    private final PagoService service;
    public PagoController(PagoService service) {
        this.service = service;
    }
    @GetMapping
    public List<PagoDTO> listar() {
        return service.listar();
    }
    @GetMapping("/{id}")
    public PagoDTO buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
    @PostMapping
    public PagoDTO guardar(@RequestBody PagoDTO dto) {
        return service.guardar(dto);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
