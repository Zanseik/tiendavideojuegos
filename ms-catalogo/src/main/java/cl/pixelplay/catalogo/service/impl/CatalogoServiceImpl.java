package cl.pixelplay.catalogo.service.impl;

import cl.pixelplay.catalogo.dto.CatalogoDTO;
import cl.pixelplay.catalogo.entity.Catalogo;
import cl.pixelplay.catalogo.mapper.CatalogoMapper;
import cl.pixelplay.catalogo.repository.CatalogoRepository;
import cl.pixelplay.catalogo.service.CatalogoService;
import cl.pixelplay.catalogo.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CatalogoServiceImpl implements CatalogoService {
    private final CatalogoRepository repository;
    public CatalogoServiceImpl(CatalogoRepository repository) {
        this.repository = repository;
    }
    public List<CatalogoDTO> listar() {
        return repository.findAll().stream().map(CatalogoMapper::toDTO).collect(Collectors.toList());
    }
    public CatalogoDTO buscarPorId(Long id) {
        Catalogo entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Catalogo no encontrado"));
        return CatalogoMapper.toDTO(entity);
    }
    public CatalogoDTO guardar(CatalogoDTO dto) {
        return CatalogoMapper.toDTO(repository.save(CatalogoMapper.toEntity(dto)));
    }
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
