package cl.pixelplay.biblioteca.service;

import cl.pixelplay.biblioteca.dto.BibliotecaDTO;
import java.util.List;

public interface BibliotecaService {
    List<BibliotecaDTO> listar();
    BibliotecaDTO buscarPorId(Long id);
    BibliotecaDTO guardar(BibliotecaDTO dto);
    void eliminar(Long id);
}
