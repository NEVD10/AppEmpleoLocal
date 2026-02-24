package pe.edu.appempleoslocal.Models.Entities;

import com.google.gson.annotations.SerializedName;

/**
 * Entidad Habilidad.
 * Representa una habilidad (técnica o blanda) que puede tener un postulante
 * o que puede requerir una oferta.
 * Mapea la tabla 'Habilidades' en la base de datos.
 */
public class Habilidad {

    @SerializedName("id")
    private Integer id;

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("tipo")
    private String tipo; // HARD (técnicas), SOFT (blandas)

    // ==================== CONSTRUCTORES ====================

    public Habilidad() {
    }

    public Habilidad(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public Habilidad(Integer id, String nombre, String tipo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    // ==================== GETTERS Y SETTERS ====================

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "Habilidad{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}

