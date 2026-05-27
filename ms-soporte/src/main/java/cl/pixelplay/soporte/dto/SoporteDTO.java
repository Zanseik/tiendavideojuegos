package cl.pixelplay.soporte.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SoporteDTO {
    
    private Long id;
    private Long usuarioId;
    private String asunto;
    private String descripcion;
    private String estado;
    private LocalDateTime fechaCreacion;
}