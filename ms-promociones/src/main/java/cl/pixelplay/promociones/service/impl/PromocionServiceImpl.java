package cl.pixelplay.promociones.service.impl;

import cl.pixelplay.promociones.dto.PromocionDTO;
import cl.pixelplay.promociones.entity.Promocion;
import cl.pixelplay.promociones.mapper.PromocionMapper;
import cl.pixelplay.promociones.repository.PromocionRepository;
import cl.pixelplay.promociones.service.PromocionService;
import cl.pixelplay.promociones.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PromocionServiceImpl implements PromocionService {
    private final PromocionRepository repository;
    public PromocionServiceImpl(PromocionRepository repository) {
        this.repository = repository;
    }
    public List<PromocionDTO> listar() {
        return repository.findAll().stream().map(PromocionMapper::toDTO).collect(Collectors.toList());
    }
    public PromocionDTO buscarPorId(Long id) {
        Promocion entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Promocion no encontrado"));
        return PromocionMapper.toDTO(entity);
    }
    public PromocionDTO guardar(PromocionDTO dto) {
        return PromocionMapper.toDTO(repository.save(PromocionMapper.toEntity(dto)));
    }
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
