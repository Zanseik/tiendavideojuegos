package cl.pixelplay.pagos.service.impl;

import cl.pixelplay.pagos.dto.PagoDTO;
import cl.pixelplay.pagos.entity.Pago;
import cl.pixelplay.pagos.mapper.PagoMapper;
import cl.pixelplay.pagos.repository.PagoRepository;
import cl.pixelplay.pagos.service.PagoService;
import cl.pixelplay.pagos.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PagoServiceImpl implements PagoService {
    private final PagoRepository repository;
    public PagoServiceImpl(PagoRepository repository) {
        this.repository = repository;
    }
    public List<PagoDTO> listar() {
        return repository.findAll().stream().map(PagoMapper::toDTO).collect(Collectors.toList());
    }
    public PagoDTO buscarPorId(Long id) {
        Pago entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado"));
        return PagoMapper.toDTO(entity);
    }
    public PagoDTO guardar(PagoDTO dto) {
        return PagoMapper.toDTO(repository.save(PagoMapper.toEntity(dto)));
    }
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
