package cl.pixelplay.usuarios.service;

import cl.pixelplay.usuarios.dto.UsuarioDTO;
import java.util.List;

public interface UsuarioService {
    List<UsuarioDTO> listar();
    UsuarioDTO buscarPorId(Long id);
    UsuarioDTO guardar(UsuarioDTO dto);
    void eliminar(Long id);
}
