package cl.pixelplay.pedidos.service.impl;

import cl.pixelplay.pedidos.dto.PedidoDTO;
import cl.pixelplay.pedidos.entity.Pedido;
import cl.pixelplay.pedidos.mapper.PedidoMapper;
import cl.pixelplay.pedidos.repository.PedidoRepository;
import cl.pixelplay.pedidos.service.PedidoService;
import cl.pixelplay.pedidos.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoServiceImpl implements PedidoService {
    private final PedidoRepository repository;
    public PedidoServiceImpl(PedidoRepository repository) {
        this.repository = repository;
    }
    public List<PedidoDTO> listar() {
        return repository.findAll().stream().map(PedidoMapper::toDTO).collect(Collectors.toList());
    }
    public PedidoDTO buscarPorId(Long id) {
        Pedido entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado"));
        return PedidoMapper.toDTO(entity);
    }
    public PedidoDTO guardar(PedidoDTO dto) {
        return PedidoMapper.toDTO(repository.save(PedidoMapper.toEntity(dto)));
    }
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
