package cl.pixelplay.usuarios.service.impl;

import cl.pixelplay.usuarios.dto.UsuarioDTO;
import cl.pixelplay.usuarios.entity.Usuario;
import cl.pixelplay.usuarios.mapper.UsuarioMapper;
import cl.pixelplay.usuarios.repository.UsuarioRepository;
import cl.pixelplay.usuarios.service.UsuarioService;
import cl.pixelplay.usuarios.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioRepository repository;
    public UsuarioServiceImpl(UsuarioRepository repository) {
        this.repository = repository;
    }
    public List<UsuarioDTO> listar() {
        return repository.findAll().stream().map(UsuarioMapper::toDTO).collect(Collectors.toList());
    }
    public UsuarioDTO buscarPorId(Long id) {
        Usuario entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        return UsuarioMapper.toDTO(entity);
    }
    public UsuarioDTO guardar(UsuarioDTO dto) {
        return UsuarioMapper.toDTO(repository.save(UsuarioMapper.toEntity(dto)));
    }
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
