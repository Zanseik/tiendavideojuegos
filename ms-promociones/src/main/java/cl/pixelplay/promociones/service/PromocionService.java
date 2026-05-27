package cl.pixelplay.promociones.service;

import cl.pixelplay.promociones.dto.PromocionDTO;
import java.util.List;

public interface PromocionService {
    List<PromocionDTO> listar();
    PromocionDTO buscarPorId(Long id);
    PromocionDTO guardar(PromocionDTO dto);
    void eliminar(Long id);
}
