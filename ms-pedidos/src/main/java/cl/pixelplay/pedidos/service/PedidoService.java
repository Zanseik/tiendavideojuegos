package cl.pixelplay.pedidos.service;

import cl.pixelplay.pedidos.dto.PedidoDTO;
import java.util.List;

public interface PedidoService {
    List<PedidoDTO> listar();
    PedidoDTO buscarPorId(Long id);
    PedidoDTO guardar(PedidoDTO dto);
    void eliminar(Long id);
}
