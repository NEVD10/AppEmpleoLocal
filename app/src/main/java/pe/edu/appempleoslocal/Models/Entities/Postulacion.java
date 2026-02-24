package pe.edu.appempleoslocal.Models.Entities;

import com.google.gson.annotations.SerializedName;

/**
 * Entidad Postulacion.
 * Representa la postulación de un postulante a una oferta laboral.
 * Mapea la tabla 'Postulaciones' en la base de datos.
 */
public class Postulacion {

    @SerializedName("id")
    private Integer id;

    @SerializedName("postulanteId")
    private Integer postulanteId;

    @SerializedName("ofertaId")
    private Integer ofertaId;

    @SerializedName("fechaPostulacion")
    private String fechaPostulacion;

    @SerializedName("estado")
    private String estado; // ENVIADO, EN_REVISION, ENTREVISTA, SELECCIONADO, RECHAZADO

    @SerializedName("fechaActualizacion")
    private String fechaActualizacion;

    @SerializedName("feedback")
    private String feedback;

    @SerializedName("cvUsado")
    private String cvUsado;

    @SerializedName("telefonoContacto")
    private String telefonoContacto;

    // ==================== CONSTRUCTORES ====================

    public Postulacion() {
    }

    public Postulacion(Integer postulanteId, Integer ofertaId) {
        this.postulanteId = postulanteId;
        this.ofertaId = ofertaId;
    }

    // ==================== GETTERS Y SETTERS ====================

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPostulanteId() {
        return postulanteId;
    }

    public void setPostulanteId(Integer postulanteId) {
        this.postulanteId = postulanteId;
    }

    public Integer getOfertaId() {
        return ofertaId;
    }

    public void setOfertaId(Integer ofertaId) {
        this.ofertaId = ofertaId;
    }

    public String getFechaPostulacion() {
        return fechaPostulacion;
    }

    public void setFechaPostulacion(String fechaPostulacion) {
        this.fechaPostulacion = fechaPostulacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(String fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public String getCvUsado() {
        return cvUsado;
    }

    public void setCvUsado(String cvUsado) {
        this.cvUsado = cvUsado;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "Postulacion{" +
                "id=" + id +
                ", postulanteId=" + postulanteId +
                ", ofertaId=" + ofertaId +
                ", estado='" + estado + '\'' +
                ", fechaPostulacion='" + fechaPostulacion + '\'' +
                '}';
    }
}

