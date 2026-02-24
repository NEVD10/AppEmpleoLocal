package pe.edu.appempleoslocal.Models.Entities;

import com.google.gson.annotations.SerializedName;

/**
 * Entidad Empresa.
 * Hereda de Usuario y agrega atributos específicos de la empresa.
 * Representa la tabla 'Empresas' en la base de datos.
 */
public class Empresa extends Usuario {

    @SerializedName("ruc")
    private String ruc;

    @SerializedName("razonSocial")
    private String razonSocial;

    @SerializedName("nombreComercial")
    private String nombreComercial;

    @SerializedName("descripcion")
    private String descripcion;

    @SerializedName("tamano")
    private String tamano; // PEQUENA, MEDIANA, GRANDE

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("sitioWeb")
    private String sitioWeb;

    @SerializedName("telefono")
    private String telefono;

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

    @SerializedName("estadoSunat")
    private String estadoSunat;

    @SerializedName("fechaVerificacionSunat")
    private String fechaVerificacionSunat;

    @SerializedName("verificada")
    private Boolean verificada;

    // ==================== CONSTRUCTORES ====================

    public Empresa() {
        super();
    }

    public Empresa(String ruc, String razonSocial, String email) {
        super(email, "EMPRESA");
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    // ==================== GETTERS Y SETTERS ====================

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getSitioWeb() {
        return sitioWeb;
    }

    public void setSitioWeb(String sitioWeb) {
        this.sitioWeb = sitioWeb;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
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

    public String getEstadoSunat() {
        return estadoSunat;
    }

    public void setEstadoSunat(String estadoSunat) {
        this.estadoSunat = estadoSunat;
    }

    public String getFechaVerificacionSunat() {
        return fechaVerificacionSunat;
    }

    public void setFechaVerificacionSunat(String fechaVerificacionSunat) {
        this.fechaVerificacionSunat = fechaVerificacionSunat;
    }

    public Boolean getVerificada() {
        return verificada;
    }

    public void setVerificada(Boolean verificada) {
        this.verificada = verificada;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "Empresa{" +
                "id=" + getId() +
                ", ruc='" + ruc + '\'' +
                ", razonSocial='" + razonSocial + '\'' +
                ", email='" + getEmail() + '\'' +
                ", verificada=" + verificada +
                '}';
    }
}

