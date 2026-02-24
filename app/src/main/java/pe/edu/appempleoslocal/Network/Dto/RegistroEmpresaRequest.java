package pe.edu.appempleoslocal.Network.Dto;

import com.google.gson.annotations.SerializedName;

/**
 * DTO para la petición de registro de una empresa.
 * Contiene todos los datos necesarios para crear una cuenta de empresa.
 * Los campos coinciden con la entidad Empresa en la API C#.
 */
public class RegistroEmpresaRequest {

    // ==================== Datos de cuenta ====================
    @SerializedName("email")
    private String email;

    @SerializedName("password")
    private String password;

    // ==================== Datos de empresa ====================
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

    @SerializedName("sitioWeb")
    private String sitioWeb;

    @SerializedName("telefono")
    private String telefono;

    // ==================== Ubicación ====================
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

    // ==================== Datos adicionales ====================
    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("tokenFCM")
    private String tokenFCM;

    // ==================== CONSTRUCTORES ====================

    public RegistroEmpresaRequest() {
    }

    public RegistroEmpresaRequest(String email, String password, String ruc, String razonSocial) {
        this.email = email;
        this.password = password;
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    // ==================== GETTERS Y SETTERS ====================

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getTokenFCM() {
        return tokenFCM;
    }

    public void setTokenFCM(String tokenFCM) {
        this.tokenFCM = tokenFCM;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "RegistroEmpresaRequest{" +
                "email='" + email + '\'' +
                ", ruc='" + ruc + '\'' +
                ", razonSocial='" + razonSocial + '\'' +
                ", nombreComercial='" + nombreComercial + '\'' +
                '}';
    }
}

