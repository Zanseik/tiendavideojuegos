package cl.pixelplay.biblioteca.service.impl;

import cl.pixelplay.biblioteca.dto.BibliotecaDTO;
import cl.pixelplay.biblioteca.entity.Biblioteca;
import cl.pixelplay.biblioteca.mapper.BibliotecaMapper;
import cl.pixelplay.biblioteca.repository.BibliotecaRepository;
import cl.pixelplay.biblioteca.service.BibliotecaService;
import cl.pixelplay.biblioteca.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BibliotecaServiceImpl implements BibliotecaService {
    private final BibliotecaRepository repository;
    public BibliotecaServiceImpl(BibliotecaRepository repository) {
        this.repository = repository;
    }
    public List<BibliotecaDTO> listar() {
        return repository.findAll().stream().map(BibliotecaMapper::toDTO).collect(Collectors.toList());
    }
    public BibliotecaDTO buscarPorId(Long id) {
        Biblioteca entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Biblioteca no encontrado"));
        return BibliotecaMapper.toDTO(entity);
    }
    public BibliotecaDTO guardar(BibliotecaDTO dto) {
        return BibliotecaMapper.toDTO(repository.save(BibliotecaMapper.toEntity(dto)));
    }
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
