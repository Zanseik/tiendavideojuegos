package cl.pixelplay.notificaciones.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "notificacions")
public class Notificacion {
    @Id
    private Long id;
    private Long usuarioId;
    private String titulo;
    private String mensaje;
    private Boolean leido;

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Long getUsuarioId() { return usuarioId; }

    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getMensaje() { return mensaje; }

    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public Boolean getLeido() { return leido; }

    public void setLeido(Boolean leido) { this.leido = leido; }
}
