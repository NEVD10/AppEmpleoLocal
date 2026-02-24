package pe.edu.appempleoslocal.Models.Entities;

import com.google.gson.annotations.SerializedName;

/**
 * Entidad Oferta.
 * Representa una oferta laboral publicada por una empresa.
 * Mapea la tabla 'Ofertas' en la base de datos.
 */
public class Oferta {

    @SerializedName("id")
    private Integer id;

    @SerializedName("empresaId")
    private Integer empresaId;

    @SerializedName("titulo")
    private String titulo;

    @SerializedName("area")
    private String area;

    @SerializedName("vacantes")
    private Integer vacantes;

    @SerializedName("descripcion")
    private String descripcion;

    @SerializedName("modalidad")
    private String modalidad; // PRESENCIAL, REMOTO, HIBRIDA

    @SerializedName("jornada")
    private String jornada; // COMPLETA, MEDIA, PRACTICA

    @SerializedName("salarioMin")
    private Double salarioMin;

    @SerializedName("salarioMax")
    private Double salarioMax;

    @SerializedName("moneda")
    private String moneda; // PEN, USD, etc.

    @SerializedName("experienciaRequerida")
    private String experienciaRequerida;

    @SerializedName("educacionMinima")
    private String educacionMinima;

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

    @SerializedName("fechaPublicacion")
    private String fechaPublicacion;

    @SerializedName("fechaExpiracion")
    private String fechaExpiracion;

    @SerializedName("estado")
    private String estado; // ACTIVA, FINALIZADA, BORRADOR

    // ==================== CONSTRUCTORES ====================

    public Oferta() {
    }

    public Oferta(String titulo, Integer empresaId) {
        this.titulo = titulo;
        this.empresaId = empresaId;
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

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public Integer getVacantes() {
        return vacantes;
    }

    public void setVacantes(Integer vacantes) {
        this.vacantes = vacantes;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public String getJornada() {
        return jornada;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    public Double getSalarioMin() {
        return salarioMin;
    }

    public void setSalarioMin(Double salarioMin) {
        this.salarioMin = salarioMin;
    }

    public Double getSalarioMax() {
        return salarioMax;
    }

    public void setSalarioMax(Double salarioMax) {
        this.salarioMax = salarioMax;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public String getExperienciaRequerida() {
        return experienciaRequerida;
    }

    public void setExperienciaRequerida(String experienciaRequerida) {
        this.experienciaRequerida = experienciaRequerida;
    }

    public String getEducacionMinima() {
        return educacionMinima;
    }

    public void setEducacionMinima(String educacionMinima) {
        this.educacionMinima = educacionMinima;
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

    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public String getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(String fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "Oferta{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", empresaId=" + empresaId +
                ", area='" + area + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}

