package pe.edu.appempleoslocal.Models.Entities;

import com.google.gson.annotations.SerializedName;

/**
 * Entidad base Usuario.
 * Clase padre para Postulante, Empresa y Admin.
 * Representa la tabla 'Usuarios' en la base de datos.
 */
public class Usuario {

    @SerializedName("id")
    private Integer id;

    @SerializedName("email")
    private String email;

    @SerializedName("rol")
    private String rol; // POSTULANTE, EMPRESA, ADMIN

    @SerializedName("tokenFCM")
    private String tokenFCM;

    @SerializedName("fechaRegistro")
    private String fechaRegistro;

    // ==================== CONSTRUCTORES ====================

    public Usuario() {
    }

    public Usuario(String email, String rol) {
        this.email = email;
        this.rol = rol;
    }

    public Usuario(Integer id, String email, String rol, String tokenFCM, String fechaRegistro) {
        this.id = id;
        this.email = email;
        this.rol = rol;
        this.tokenFCM = tokenFCM;
        this.fechaRegistro = fechaRegistro;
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

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", rol='" + rol + '\'' +
                ", fechaRegistro='" + fechaRegistro + '\'' +
                '}';
    }
}

