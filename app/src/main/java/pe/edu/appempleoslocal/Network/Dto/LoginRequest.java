package pe.edu.appempleoslocal.Network.Dto;

import com.google.gson.annotations.SerializedName;

/**
 * DTO para la petición de login.
 * Contiene las credenciales del usuario (email y contraseña).
 */
public class LoginRequest {

    @SerializedName("email")
    private String email;

    @SerializedName("password")
    private String password;

    // ==================== CONSTRUCTORES ====================

    public LoginRequest() {
    }

    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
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

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "LoginRequest{" +
                "email='" + email + '\'' +
                '}';
    }
}

