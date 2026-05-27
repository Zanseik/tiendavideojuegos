package cl.pixelplay.pedidos.mapper;

import cl.pixelplay.pedidos.dto.PedidoDTO;
import cl.pixelplay.pedidos.entity.Pedido;

public class PedidoMapper {

    public static PedidoDTO toDTO(Pedido entity) {
        PedidoDTO dto = new PedidoDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        return dto;
    }

    public static Pedido toEntity(PedidoDTO dto) {
        Pedido entity = new Pedido();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        return entity;
    }
}
