package cl.pixelplay.catalogo.service;

import cl.pixelplay.catalogo.dto.CatalogoDTO;
import java.util.List;

public interface CatalogoService {
    List<CatalogoDTO> listar();
    CatalogoDTO buscarPorId(Long id);
    CatalogoDTO guardar(CatalogoDTO dto);
    void eliminar(Long id);
}
