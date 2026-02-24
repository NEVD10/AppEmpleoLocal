package pe.edu.appempleoslocal.Models.Entities;

import com.google.gson.annotations.SerializedName;

/**
 * Entidad Notificacion.
 * Representa una notificación recibida por un usuario.
 * Mapea la tabla 'Notificaciones' en la base de datos.
 */
public class Notificacion {

    @SerializedName("id")
    private Integer id;

    @SerializedName("usuarioId")
    private Integer usuarioId;

    @SerializedName("tipo")
    private String tipo; // PROXIMIDAD, POSTULACION, EVENTO, GENERAL

    @SerializedName("titulo")
    private String titulo;

    @SerializedName("contenido")
    private String contenido;

    @SerializedName("data")
    private String data; // JSON con datos adicionales

    @SerializedName("leida")
    private Boolean leida;

    @SerializedName("fechaCreacion")
    private String fechaCreacion;

    @SerializedName("fechaExpiracion")
    private String fechaExpiracion;

    // ==================== CONSTRUCTORES ====================

    public Notificacion() {
    }

    public Notificacion(Integer usuarioId, String tipo, String titulo, String contenido) {
        this.usuarioId = usuarioId;
        this.tipo = tipo;
        this.titulo = titulo;
        this.contenido = contenido;
        this.leida = false;
    }

    // ==================== GETTERS Y SETTERS ====================

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public Boolean getLeida() {
        return leida;
    }

    public void setLeida(Boolean leida) {
        this.leida = leida;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(String fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "Notificacion{" +
                "id=" + id +
                ", usuarioId=" + usuarioId +
                ", tipo='" + tipo + '\'' +
                ", titulo='" + titulo + '\'' +
                ", leida=" + leida +
                ", fechaCreacion='" + fechaCreacion + '\'' +
                '}';
    }
}

