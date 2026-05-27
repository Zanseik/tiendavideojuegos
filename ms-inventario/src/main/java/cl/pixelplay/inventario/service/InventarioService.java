package cl.pixelplay.inventario.service;

import cl.pixelplay.inventario.dto.InventarioDTO;
import java.util.List;

public interface InventarioService {
    List<InventarioDTO> listar();
    InventarioDTO buscarPorId(Long id);
    InventarioDTO guardar(InventarioDTO dto);
    void eliminar(Long id);
}
