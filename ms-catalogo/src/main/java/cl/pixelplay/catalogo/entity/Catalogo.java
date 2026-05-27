package cl.pixelplay.catalogo.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "catalogos") 
public class Catalogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String descripcion;
    private Long categoriaId;
    private Long juegoId;

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Long getCategoriaId() { return categoriaId; }

    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }

    public Long getJuegoId() { return juegoId; }

    public void setJuegoId(Long juegoId) { this.juegoId = juegoId; }
}
