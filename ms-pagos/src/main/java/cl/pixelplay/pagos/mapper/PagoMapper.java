package cl.pixelplay.pagos.mapper;

import cl.pixelplay.pagos.dto.PagoDTO;
import cl.pixelplay.pagos.entity.Pago;

public class PagoMapper {

    public static PagoDTO toDTO(Pago entity) {
        PagoDTO dto = new PagoDTO();

        dto.setId(entity.getId());
        dto.setCompraId(entity.getCompraId());
        dto.setMetodoPago(entity.getMetodoPago());
        dto.setMonto(entity.getMonto());
        dto.setEstado(entity.getEstado());

        return dto;
    }

    public static Pago toEntity(PagoDTO dto) {
        Pago entity = new Pago();

        entity.setId(dto.getId());
        entity.setCompraId(dto.getCompraId());
        entity.setMetodoPago(dto.getMetodoPago());
        entity.setMonto(dto.getMonto());
        entity.setEstado(dto.getEstado());

        return entity;
    }
}
