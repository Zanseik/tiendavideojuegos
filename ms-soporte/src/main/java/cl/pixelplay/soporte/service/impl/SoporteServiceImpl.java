package cl.pixelplay.soporte.service.impl;

import cl.pixelplay.soporte.dto.SoporteDTO;
import cl.pixelplay.soporte.entity.Soporte; // CORREGIDO: Mayúscula
import cl.pixelplay.soporte.mapper.SoporteMapper; // CORREGIDO: Mayúscula
import cl.pixelplay.soporte.repository.SoporteRepository;
import cl.pixelplay.soporte.service.SoporteService; // CORREGIDO: Mayúscula
import cl.pixelplay.soporte.exception.ResourceNotFoundException;
import lombok.extern.slf4j.Slf4j; // IMPORTACIÓN DE LOGS
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j // ACTIVAMOS LOS LOGS
public class SoporteServiceImpl implements SoporteService { // CORREGIDO: Mayúscula

    private final SoporteRepository repository;
    private final SoporteMapper mapper; // CORREGIDO: Inyectamos el mapper correctamente

    // Inyección de dependencias mediante el constructor
    public SoporteServiceImpl(SoporteRepository repository, SoporteMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<SoporteDTO> listar() {
        log.info("[ms-soporte] Obteniendo la lista completa de tickets desde la base de datos");
        return repository.findAll().stream()
                .map(mapper::toDto) // Usamos la instancia inyectada
                .collect(Collectors.toList());
    }

    @Override
    public SoporteDTO buscarPorId(Long id) {
        log.info("[ms-soporte] Buscando en base de datos el ticket con ID: {}", id);
        Soporte entity = repository.findById(id) // CORREGIDO: Mayúscula
                .orElseThrow(() -> {
                    log.warn("[ms-soporte] Fallo en la búsqueda: No se encontró el ticket con ID {}", id);
                    return new ResourceNotFoundException("Soporte no encontrado");
                });
        return mapper.toDto(entity);
    }

    @Override
    public SoporteDTO guardar(SoporteDTO dto) {
        log.info("[ms-soporte] Procesando guardado de un nuevo ticket de soporte");
        Soporte entity = mapper.toEntity(dto); // CORREGIDO: Mayúscula
        Soporte guardado = repository.save(entity); // CORREGIDO: Mayúscula
        return mapper.toDto(guardado);
    }

    @Override
    public void eliminar(Long id) {
        log.info("[ms-soporte] Ejecutando eliminación del ticket con ID: {}", id);
        repository.deleteById(id);
    }
}