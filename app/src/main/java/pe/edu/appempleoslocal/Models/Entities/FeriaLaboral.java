package pe.edu.appempleoslocal.Models.Entities;

import com.google.gson.annotations.SerializedName;

/**
 * Entidad FeriaLaboral.
 * Representa un evento de feria laboral o reclutamiento.
 * Mapea la tabla 'FeriasLaborales' en la base de datos.
 */
public class FeriaLaboral {

    @SerializedName("id")
    private Integer id;

    @SerializedName("titulo")
    private String titulo;

    @SerializedName("organizador")
    private String organizador;

    @SerializedName("descripcion")
    private String descripcion;

    @SerializedName("fecha")
    private String fecha; // Formato: yyyy-MM-dd

    @SerializedName("horaInicio")
    private String horaInicio; // Formato: HH:mm

    @SerializedName("horaFin")
    private String horaFin; // Formato: HH:mm

    @SerializedName("direccion")
    private String direccion;

    @SerializedName("departamento")
    private String departamento;

    @SerializedName("provincia")
    private String provincia;

    @SerializedName("distrito")
    private String distrito;

    @SerializedName("latitud")
    private Double latitud;

    @SerializedName("longitud")
    private Double longitud;

    @SerializedName("linkMasInfo")
    private String linkMasInfo;

    @SerializedName("fuente")
    private String fuente;

    // ==================== CONSTRUCTORES ====================

    public FeriaLaboral() {
    }

    public FeriaLaboral(String titulo, String fecha, String direccion) {
        this.titulo = titulo;
        this.fecha = fecha;
        this.direccion = direccion;
    }

    // ==================== GETTERS Y SETTERS ====================

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getOrganizador() {
        return organizador;
    }

    public void setOrganizador(String organizador) {
        this.organizador = organizador;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public Double getLatitud() {
        return latitud;
    }

    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    public Double getLongitud() {
        return longitud;
    }

    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }

    public String getLinkMasInfo() {
        return linkMasInfo;
    }

    public void setLinkMasInfo(String linkMasInfo) {
        this.linkMasInfo = linkMasInfo;
    }

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "FeriaLaboral{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", fecha='" + fecha + '\'' +
                ", direccion='" + direccion + '\'' +
                ", organizador='" + organizador + '\'' +
                '}';
    }
}

