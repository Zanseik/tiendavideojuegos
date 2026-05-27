package cl.pixelplay.resenas.service.impl;

import cl.pixelplay.resenas.dto.ResenaDTO;
import cl.pixelplay.resenas.entity.Resena;
import cl.pixelplay.resenas.mapper.ResenaMapper;
import cl.pixelplay.resenas.repository.ResenaRepository;
import cl.pixelplay.resenas.service.ResenaService;
import cl.pixelplay.resenas.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class ResenaServiceImpl implements ResenaService {
    private final ResenaRepository repository;
    public ResenaServiceImpl(ResenaRepository repository) {
        this.repository = repository;
    }
    public List<ResenaDTO> listar() {
        return repository.findAll().stream().map(ResenaMapper::toDTO).collect(Collectors.toList());
    }
    public ResenaDTO buscarPorId(Long id) {
        Long id2 = Objects.requireNonNull(id);
        Resena entity = repository.findById(id2).orElseThrow(() -> new ResourceNotFoundException("Resena no encontrado"));
        return ResenaMapper.toDTO(entity);
    }
    public ResenaDTO guardar(ResenaDTO dto) {
        Resena resena = Objects.requireNonNull(ResenaMapper.toEntity(dto));
        return ResenaMapper.toDTO(repository.save(resena));
    }
    public void eliminar(Long id) {
        Long id2 = Objects.requireNonNull(id);
        repository.deleteById(id2);
    }
}
