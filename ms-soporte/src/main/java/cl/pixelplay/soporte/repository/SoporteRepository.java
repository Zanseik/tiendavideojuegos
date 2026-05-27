package cl.pixelplay.soporte.repository;

import cl.pixelplay.soporte.entity.Soporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SoporteRepository extends JpaRepository<Soporte, Long> {
    
    // Método personalizado útil para buscar los tickets de un gamer específico
    List<Soporte> findByUsuarioId(Long usuarioId);
}