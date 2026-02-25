package pe.edu.appempleoslocal.Network;

import java.util.List;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import pe.edu.appempleoslocal.Network.Dto.LoginRequest;
import pe.edu.appempleoslocal.Network.Dto.LoginResponse;
import pe.edu.appempleoslocal.Network.Dto.RegistroEmpresaRequest;
import pe.edu.appempleoslocal.Network.Dto.RecuperarContrasenaRequest;
import pe.edu.appempleoslocal.Network.Dto.MensajeResponse;
import pe.edu.appempleoslocal.Models.Entities.Habilidad;

public interface ApiService {

    @POST("auth/login")
    Call<LoginResponse> login(@Body LoginRequest loginRequest);

    @Multipart
    @POST("auth/registro/postulante")
    Call<LoginResponse> registroPostulante(
            @Part("Nombre") RequestBody nombre,
            @Part("Apellido") RequestBody apellido,
            @Part("Email") RequestBody email,
            @Part("Password") RequestBody password,
            @Part("TipoDocumento") RequestBody tipoDocumento,
            @Part("NumeroDocumento") RequestBody numeroDocumento,
            @Part("FechaNacimiento") RequestBody fechaNacimiento,
            @Part("Telefono") RequestBody telefono,
            @Part("Departamento") RequestBody departamento,
            @Part("Provincia") RequestBody provincia,
            @Part("Distrito") RequestBody distrito,
            @Part("Latitud") RequestBody latitud,
            @Part("Longitud") RequestBody longitud,
            @Part("HabilidadesIds") RequestBody habilidadesIds,
            @Part MultipartBody.Part archivoCV
    );

    @POST("auth/registro/empresa")
    Call<pe.edu.appempleoslocal.Network.Dto.EmpresaResponse> registroEmpresa(@Body RegistroEmpresaRequest registroEmpresaRequest);

    @POST("auth/recuperar-contrasena")
    Call<MensajeResponse> recuperarContrasena(@Body RecuperarContrasenaRequest recuperarContrasenaRequest);

    @GET("habilidades")
    Call<List<Habilidad>> getHabilidades();
}
