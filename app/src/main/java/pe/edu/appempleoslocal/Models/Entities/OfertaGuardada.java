package pe.edu.appempleoslocal.Models.Entities;

import com.google.gson.annotations.SerializedName;

/**
 * Entidad OfertaGuardada.
 * Representa una oferta guardada por un postulante para ver offline.
 * La oferta completa se guarda como JSON en el atributo ofertaData.
 * Mapea la tabla 'OfertasGuardadas' en la base de datos (Room).
 */
public class OfertaGuardada {

    @SerializedName("id")
    private Integer id;

    @SerializedName("postulanteId")
    private Integer postulanteId;

    @SerializedName("ofertaId")
    private Integer ofertaId;

    @SerializedName("fechaGuardado")
    private String fechaGuardado;

    @SerializedName("sincronizado")
    private Boolean sincronizado;

    @SerializedName("ofertaData")
    private String ofertaData; // JSON serializado de la oferta completa

    // ==================== CONSTRUCTORES ====================

    public OfertaGuardada() {
    }

    public OfertaGuardada(Integer postulanteId, Integer ofertaId, String ofertaData) {
        this.postulanteId = postulanteId;
        this.ofertaId = ofertaId;
        this.ofertaData = ofertaData;
        this.sincronizado = true;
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

    public String getFechaGuardado() {
        return fechaGuardado;
    }

    public void setFechaGuardado(String fechaGuardado) {
        this.fechaGuardado = fechaGuardado;
    }

    public Boolean getSincronizado() {
        return sincronizado;
    }

    public void setSincronizado(Boolean sincronizado) {
        this.sincronizado = sincronizado;
    }

    public String getOfertaData() {
        return ofertaData;
    }

    public void setOfertaData(String ofertaData) {
        this.ofertaData = ofertaData;
    }

    // ==================== MÉTODOS ====================

    /**
     * Deserializa el JSON de ofertaData a un objeto Oferta.
     * Requiere importar Gson.
     *
     * @return Objeto Oferta o null si hay error
     */
    public Oferta deserializarOferta() {
        try {
            if (ofertaData != null && !ofertaData.isEmpty()) {
                com.google.gson.Gson gson = new com.google.gson.Gson();
                return gson.fromJson(ofertaData, Oferta.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public String toString() {
        return "OfertaGuardada{" +
                "id=" + id +
                ", postulanteId=" + postulanteId +
                ", ofertaId=" + ofertaId +
                ", fechaGuardado='" + fechaGuardado + '\'' +
                ", sincronizado=" + sincronizado +
                '}';
    }
}

