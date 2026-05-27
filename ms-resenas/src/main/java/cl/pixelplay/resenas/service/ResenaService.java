package cl.pixelplay.resenas.service;

import cl.pixelplay.resenas.dto.ResenaDTO;
import java.util.List;

public interface ResenaService {
    List<ResenaDTO> listar();
    ResenaDTO buscarPorId(Long id);
    ResenaDTO guardar(ResenaDTO dto);
    void eliminar(Long id);
}
