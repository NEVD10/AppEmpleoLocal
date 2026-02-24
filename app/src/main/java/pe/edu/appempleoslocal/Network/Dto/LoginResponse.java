package pe.edu.appempleoslocal.Network.Dto;

import com.google.gson.annotations.SerializedName;
import com.google.gson.JsonObject;
import pe.edu.appempleoslocal.Models.Entities.Usuario;

/**
 * DTO para la respuesta de login.
 * Contiene el token JWT y los datos del usuario autenticado.
 * El usuario puede ser un objeto genérico (JsonObject) o deserializarse a Postulante/Empresa.
 */
public class LoginResponse {

    @SerializedName("token")
    private String token;

    @SerializedName("usuario")
    private Usuario usuario;

    @SerializedName("rol")
    private String rol;

    @SerializedName("mensaje")
    private String mensaje;

    @SerializedName("exitoso")
    private Boolean exitoso;

    // ==================== CONSTRUCTORES ====================

    public LoginResponse() {
    }

    public LoginResponse(String token, Usuario usuario) {
        this.token = token;
        this.usuario = usuario;
        this.exitoso = true;
    }

    public LoginResponse(String token, Usuario usuario, String rol) {
        this.token = token;
        this.usuario = usuario;
        this.rol = rol;
        this.exitoso = true;
    }

    // ==================== GETTERS Y SETTERS ====================

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Boolean getExitoso() {
        return exitoso;
    }

    public void setExitoso(Boolean exitoso) {
        this.exitoso = exitoso;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "LoginResponse{" +
                "token='" + (token != null ? token.substring(0, Math.min(10, token.length())) + "..." : "null") + '\'' +
                ", rol='" + rol + '\'' +
                ", usuario=" + usuario +
                ", exitoso=" + exitoso +
                '}';
    }
}

