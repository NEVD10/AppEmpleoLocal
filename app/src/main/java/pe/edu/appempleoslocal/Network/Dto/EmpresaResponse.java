package pe.edu.appempleoslocal.Network.Dto;

import com.google.gson.annotations.SerializedName;

/**
 * DTO para la respuesta de registro o consulta de empresa.
 * Extiende los datos básicos del usuario con información específica de la empresa.
 * Campos coinciden con la entidad Empresa en la API C#.
 */
public class EmpresaResponse {

    // Datos base del usuario
    @SerializedName("id")
    private Integer id;

    @SerializedName("email")
    private String email;

    @SerializedName("rol")
    private String rol;

    @SerializedName("tokenFCM")
    private String tokenFCM;

    @SerializedName("fechaRegistro")
    private String fechaRegistro;

    // Datos de empresa
    @SerializedName("ruc")
    private String ruc;

    @SerializedName("razonSocial")
    private String razonSocial;

    @SerializedName("nombreComercial")
    private String nombreComercial;

    @SerializedName("descripcion")
    private String descripcion;

    @SerializedName("tamano")
    private String tamano;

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

    @SerializedName("activo")
    private Boolean activo;

    // Token JWT (para respuestas de login)
    @SerializedName("token")
    private String token;

    // ==================== CONSTRUCTORES ====================

    public EmpresaResponse() {
    }

    public EmpresaResponse(String email, String ruc, String razonSocial) {
        this.email = email;
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    // ==================== GETTERS Y SETTERS ====================

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getTokenFCM() {
        return tokenFCM;
    }

    public void setTokenFCM(String tokenFCM) {
        this.tokenFCM = tokenFCM;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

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

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "EmpresaResponse{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", ruc='" + ruc + '\'' +
                ", razonSocial='" + razonSocial + '\'' +
                ", rol='" + rol + '\'' +
                '}';
    }
}

