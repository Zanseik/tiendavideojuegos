package cl.pixelplay.pagos.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "pagos")
public class Pago {
    @Id
    private Long id;
    private Long compraId;
    private String metodoPago;
    private Double monto;
    private String estado;

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Long getCompraId() { return compraId; }

    public void setCompraId(Long compraId) { this.compraId = compraId; }

    public String getMetodoPago() { return metodoPago; }

    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public Double getMonto() { return monto; }

    public void setMonto(Double monto) { this.monto = monto; }

    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }
}
