package pe.edu.appempleoslocal.Network.Dto;

import com.google.gson.annotations.SerializedName;

/**
 * DTO para respuestas genéricas con un simple mensaje.
 * Se utiliza para endpoints que solo devuelven un mensaje de confirmación.
 */
public class MensajeResponse {

    @SerializedName("mensaje")
    private String mensaje;

    @SerializedName("exitoso")
    private Boolean exitoso;

    @SerializedName("codigo")
    private String codigo;

    // ==================== CONSTRUCTORES ====================

    public MensajeResponse() {
    }

    public MensajeResponse(String mensaje) {
        this.mensaje = mensaje;
        this.exitoso = true;
    }

    public MensajeResponse(String mensaje, Boolean exitoso) {
        this.mensaje = mensaje;
        this.exitoso = exitoso;
    }

    public MensajeResponse(String mensaje, Boolean exitoso, String codigo) {
        this.mensaje = mensaje;
        this.exitoso = exitoso;
        this.codigo = codigo;
    }

    // ==================== GETTERS Y SETTERS ====================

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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "MensajeResponse{" +
                "mensaje='" + mensaje + '\'' +
                ", exitoso=" + exitoso +
                ", codigo='" + codigo + '\'' +
                '}';
    }
}

