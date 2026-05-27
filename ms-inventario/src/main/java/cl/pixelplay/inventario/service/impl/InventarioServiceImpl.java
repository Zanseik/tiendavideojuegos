package cl.pixelplay.inventario.service.impl;

import cl.pixelplay.inventario.dto.InventarioDTO;
import cl.pixelplay.inventario.entity.Inventario;
import cl.pixelplay.inventario.mapper.InventarioMapper;
import cl.pixelplay.inventario.repository.InventarioRepository;
import cl.pixelplay.inventario.service.InventarioService;
import cl.pixelplay.inventario.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventarioServiceImpl implements InventarioService {
    private final InventarioRepository repository;
    public InventarioServiceImpl(InventarioRepository repository) {
        this.repository = repository;
    }
    public List<InventarioDTO> listar() {
        return repository.findAll().stream().map(InventarioMapper::toDTO).collect(Collectors.toList());
    }
    public InventarioDTO buscarPorId(Long id) {
        Inventario entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Inventario no encontrado"));
        return InventarioMapper.toDTO(entity);
    }
    public InventarioDTO guardar(InventarioDTO dto) {
        return InventarioMapper.toDTO(repository.save(InventarioMapper.toEntity(dto)));
    }
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
