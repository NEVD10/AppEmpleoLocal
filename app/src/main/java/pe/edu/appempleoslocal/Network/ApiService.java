package pe.edu.appempleoslocal.Network;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import pe.edu.appempleoslocal.Network.Dto.LoginRequest;
import pe.edu.appempleoslocal.Network.Dto.LoginResponse;
import pe.edu.appempleoslocal.Network.Dto.RegistroPostulanteRequest;
import pe.edu.appempleoslocal.Network.Dto.RegistroEmpresaRequest;
import pe.edu.appempleoslocal.Network.Dto.RecuperarContrasenaRequest;
import pe.edu.appempleoslocal.Network.Dto.MensajeResponse;
import pe.edu.appempleoslocal.Network.Dto.PostulanteResponse;
import pe.edu.appempleoslocal.Network.Dto.EmpresaResponse;

/**
 * Interface de servicio API para Retrofit.
 * Define todos los endpoints disponibles en la API REST en C#.
 *
 * Estructura de URLs:
 * - Base: http://10.0.2.2:5000/api/
 * - Ejemplo: POST http://10.0.2.2:5000/api/auth/login
 */
public interface ApiService {

    // ==================== AUTENTICACIÓN ====================

    /**
     * Endpoint para iniciar sesión.
     *
     * @param loginRequest Objeto con email y password
     * @return Response con token JWT y datos del usuario (Postulante o Empresa)
     */
    @POST("auth/login")
    Call<LoginResponse> login(@Body LoginRequest loginRequest);

    /**
     * Endpoint para registrar un nuevo postulante.
     *
     * @param registroPostulanteRequest Objeto con datos completos del postulante
     * @return Response con el usuario creado y token JWT
     */
    @POST("auth/registro/postulante")
    Call<PostulanteResponse> registroPostulante(@Body RegistroPostulanteRequest registroPostulanteRequest);

    /**
     * Endpoint para registrar una nueva empresa.
     *
     * @param registroEmpresaRequest Objeto con datos completos de la empresa
     * @return Response con el usuario creado y token JWT
     */
    @POST("auth/registro/empresa")
    Call<EmpresaResponse> registroEmpresa(@Body RegistroEmpresaRequest registroEmpresaRequest);

    /**
     * Endpoint para recuperar contraseña.
     * Envía un correo con instrucciones al email proporcionado.
     *
     * @param recuperarContrasenaRequest Objeto con el email del usuario
     * @return Response con mensaje de confirmación
     */
    @POST("auth/recuperar-contrasena")
    Call<MensajeResponse> recuperarContrasena(@Body RecuperarContrasenaRequest recuperarContrasenaRequest);

    // ==================== FUTUROS ENDPOINTS ====================
    // Los endpoints adicionales para Postulantes, Empresas, Ofertas, etc.
    // se añadirán en futuras iteraciones siguiendo el mismo patrón.

}

