package cl.pixelplay.catalogo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.pixelplay.catalogo.entity.Catalogo;

@Repository
public interface CatalogoRepository extends JpaRepository<Catalogo, Long> {
}
