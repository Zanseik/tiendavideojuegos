package cl.pixelplay.pagos.service;

import cl.pixelplay.pagos.dto.PagoDTO;
import java.util.List;

public interface PagoService {
    List<PagoDTO> listar();
    PagoDTO buscarPorId(Long id);
    PagoDTO guardar(PagoDTO dto);
    void eliminar(Long id);
}
