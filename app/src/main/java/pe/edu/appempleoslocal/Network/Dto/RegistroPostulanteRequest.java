package pe.edu.appempleoslocal.Network.Dto;

import com.google.gson.annotations.SerializedName;

/**
 * DTO para la petición de registro de un postulante.
 * Contiene todos los datos necesarios para crear una cuenta de postulante.
 * Los campos coinciden con la entidad Postulante en la API C#.
 * Se utiliza en los tres pasos del registro (datos de cuenta, personales, CV).
 */
public class RegistroPostulanteRequest {

    // ==================== PASO 1: Datos de cuenta ====================
    @SerializedName("email")
    private String email;

    @SerializedName("password")
    private String password;

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("apellido")
    private String apellido;

    // ==================== PASO 2: Datos personales ====================
    @SerializedName("tipoDocumento")
    private String tipoDocumento;

    @SerializedName("numeroDocumento")
    private String numeroDocumento;

    @SerializedName("fechaNacimiento")
    private String fechaNacimiento; // Formato: yyyy-MM-dd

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

    // ==================== PASO 3: CV y habilidades ====================
    @SerializedName("cvUrl")
    private String cvUrl;

    @SerializedName("fotoUrl")
    private String fotoUrl;

    @SerializedName("habilidadesIds")
    private Integer[] habilidadesIds;

    // ==================== Campos opcionales ====================
    @SerializedName("tokenFCM")
    private String tokenFCM;

    // ==================== CONSTRUCTORES ====================

    public RegistroPostulanteRequest() {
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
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

    public String getCvUrl() {
        return cvUrl;
    }

    public void setCvUrl(String cvUrl) {
        this.cvUrl = cvUrl;
    }

    public String getFotoUrl() {
        return fotoUrl;
    }

    public void setFotoUrl(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }

    public Integer[] getHabilidadesIds() {
        return habilidadesIds;
    }

    public void setHabilidadesIds(Integer[] habilidadesIds) {
        this.habilidadesIds = habilidadesIds;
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
        return "RegistroPostulanteRequest{" +
                "email='" + email + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", tipoDocumento='" + tipoDocumento + '\'' +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                '}';
    }
}

