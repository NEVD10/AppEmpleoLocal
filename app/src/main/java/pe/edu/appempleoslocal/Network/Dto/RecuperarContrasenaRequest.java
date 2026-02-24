package pe.edu.appempleoslocal.Network.Dto;

import com.google.gson.annotations.SerializedName;

/**
 * DTO para la petición de recuperación de contraseña.
 * Contiene el email del usuario que desea recuperar su contraseña.
 */
public class RecuperarContrasenaRequest {

    @SerializedName("email")
    private String email;

    // ==================== CONSTRUCTORES ====================

    public RecuperarContrasenaRequest() {
    }

    public RecuperarContrasenaRequest(String email) {
        this.email = email;
    }

    // ==================== GETTERS Y SETTERS ====================

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "RecuperarContrasenaRequest{" +
                "email='" + email + '\'' +
                '}';
    }
}

