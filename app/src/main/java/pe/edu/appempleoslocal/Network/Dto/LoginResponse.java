package pe.edu.appempleoslocal.Network.Dto;

import com.google.gson.annotations.SerializedName;
import pe.edu.appempleoslocal.Models.Entities.Empresa;
import pe.edu.appempleoslocal.Models.Entities.Postulante;
import pe.edu.appempleoslocal.Models.Entities.Usuario;

/**
 * DTO para la respuesta de autenticación (Login y Registro).
 * Mapea la estructura devuelta por la API C#: { token, usuario: { Usuario, Postulante/Empresa } }
 */
public class LoginResponse {

    @SerializedName("token")
    private String token;

    @SerializedName("usuario")
    private UserData usuarioData;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public UserData getUsuarioData() {
        return usuarioData;
    }

    public void setUsuarioData(UserData usuarioData) {
        this.usuarioData = usuarioData;
    }

    /**
     * Clase interna para manejar el objeto anidado "usuario" de la API.
     */
    public static class UserData {
        @SerializedName("Usuario")
        private Usuario usuarioBase;

        @SerializedName("Postulante")
        private Postulante postulante;

        @SerializedName("Empresa")
        private Empresa empresa;

        public Usuario getUsuarioBase() {
            return usuarioBase;
        }

        public Postulante getPostulante() {
            return postulante;
        }

        public Empresa getEmpresa() {
            return empresa;
        }
    }
}
