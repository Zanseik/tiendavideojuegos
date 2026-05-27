package cl.pixelplay.inventario.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "inventarios")
public class Inventario {
    @Id
    
    private Long id;
    private Long juegoId;
    private Integer stock;
    private String ubicacion;
    private String estado;

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Long getJuegoId() { return juegoId; }

    public void setJuegoId(Long juegoId) { this.juegoId = juegoId; }

    public Integer getStock() { return stock; }

    public void setStock(Integer stock) { this.stock = stock; }

    public String getUbicacion() { return ubicacion; }

    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }
}
