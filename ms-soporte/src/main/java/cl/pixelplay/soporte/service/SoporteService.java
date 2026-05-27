package cl.pixelplay.soporte.service;

import cl.pixelplay.soporte.dto.SoporteDTO;
import java.util.List;

public interface SoporteService {
    List<SoporteDTO> listar();
    SoporteDTO buscarPorId(Long id);
    SoporteDTO guardar(SoporteDTO dto);
    void eliminar(Long id);
}
