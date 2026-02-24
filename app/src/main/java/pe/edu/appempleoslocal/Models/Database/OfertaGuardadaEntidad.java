package pe.edu.appempleoslocal.Models.Database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

/**
 * Entidad Room para almacenamiento offline de ofertas guardadas.
 * Se almacena en la tabla 'ofertaguardada' de la base de datos local.
 */
@Entity(tableName = "ofertaguardada")
@TypeConverters({DateConverter.class})
public class OfertaGuardadaEntidad {

    @PrimaryKey
    @NonNull
    private String id;

    private String postulanteId;

    private String ofertaId;

    private String fechaGuardado; // Formato: yyyy-MM-dd'T'HH:mm:ss

    private Boolean sincronizado; // true si ya se sincronizó con servidor

    private String ofertaData; // JSON serializado de la oferta completa

    // ==================== CONSTRUCTORES ====================

    public OfertaGuardadaEntidad() {
    }

    public OfertaGuardadaEntidad(@NonNull String id, String postulanteId, String ofertaId, String fechaGuardado, String ofertaData) {
        this.id = id;
        this.postulanteId = postulanteId;
        this.ofertaId = ofertaId;
        this.fechaGuardado = fechaGuardado;
        this.ofertaData = ofertaData;
        this.sincronizado = true;
    }

    // ==================== GETTERS Y SETTERS ====================

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public String getPostulanteId() {
        return postulanteId;
    }

    public void setPostulanteId(String postulanteId) {
        this.postulanteId = postulanteId;
    }

    public String getOfertaId() {
        return ofertaId;
    }

    public void setOfertaId(String ofertaId) {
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

    @Override
    public String toString() {
        return "OfertaGuardadaEntidad{" +
                "id='" + id + '\'' +
                ", postulanteId='" + postulanteId + '\'' +
                ", ofertaId='" + ofertaId + '\'' +
                ", fechaGuardado='" + fechaGuardado + '\'' +
                ", sincronizado=" + sincronizado +
                '}';
    }
}
