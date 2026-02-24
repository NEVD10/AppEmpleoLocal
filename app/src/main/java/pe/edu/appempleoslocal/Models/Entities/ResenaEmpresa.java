package pe.edu.appempleoslocal.Models.Entities;

import com.google.gson.annotations.SerializedName;

/**
 * Entidad ResenaEmpresa.
 * Representa una reseña o calificación de una empresa realizada por un postulante.
 * Mapea la tabla 'ResenaEmpresas' en la base de datos.
 */
public class ResenaEmpresa {

    @SerializedName("id")
    private Integer id;

    @SerializedName("empresaId")
    private Integer empresaId;

    @SerializedName("postulanteId")
    private Integer postulanteId;

    @SerializedName("puntajeSalario")
    private Double puntajeSalario;

    @SerializedName("puntajeAmbiente")
    private Double puntajeAmbiente;

    @SerializedName("puntajeTrato")
    private Double puntajeTrato;

    @SerializedName("comentario")
    private String comentario;

    @SerializedName("fecha")
    private String fecha;

    @SerializedName("anonimo")
    private Boolean anonimo;

    // ==================== CONSTRUCTORES ====================

    public ResenaEmpresa() {
    }

    public ResenaEmpresa(Integer empresaId, Integer postulanteId) {
        this.empresaId = empresaId;
        this.postulanteId = postulanteId;
        this.anonimo = false;
    }

    // ==================== GETTERS Y SETTERS ====================

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getEmpresaId() {
        return empresaId;
    }

    public void setEmpresaId(Integer empresaId) {
        this.empresaId = empresaId;
    }

    public Integer getPostulanteId() {
        return postulanteId;
    }

    public void setPostulanteId(Integer postulanteId) {
        this.postulanteId = postulanteId;
    }

    public Double getPuntajeSalario() {
        return puntajeSalario;
    }

    public void setPuntajeSalario(Double puntajeSalario) {
        this.puntajeSalario = puntajeSalario;
    }

    public Double getPuntajeAmbiente() {
        return puntajeAmbiente;
    }

    public void setPuntajeAmbiente(Double puntajeAmbiente) {
        this.puntajeAmbiente = puntajeAmbiente;
    }

    public Double getPuntajeTrato() {
        return puntajeTrato;
    }

    public void setPuntajeTrato(Double puntajeTrato) {
        this.puntajeTrato = puntajeTrato;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Boolean getAnonimo() {
        return anonimo;
    }

    public void setAnonimo(Boolean anonimo) {
        this.anonimo = anonimo;
    }

    // ==================== MÉTODOS ====================

    /**
     * Calcula el promedio de puntuaciones.
     *
     * @return Promedio de los tres puntajes
     */
    public Double getPromedioPuntaje() {
        if (puntajeSalario != null && puntajeAmbiente != null && puntajeTrato != null) {
            return (puntajeSalario + puntajeAmbiente + puntajeTrato) / 3.0;
        }
        return 0.0;
    }

    @Override
    public String toString() {
        return "ResenaEmpresa{" +
                "id=" + id +
                ", empresaId=" + empresaId +
                ", postulanteId=" + postulanteId +
                ", puntajeSalario=" + puntajeSalario +
                ", puntajeAmbiente=" + puntajeAmbiente +
                ", puntajeTrato=" + puntajeTrato +
                ", anonimo=" + anonimo +
                ", fecha='" + fecha + '\'' +
                '}';
    }
}

