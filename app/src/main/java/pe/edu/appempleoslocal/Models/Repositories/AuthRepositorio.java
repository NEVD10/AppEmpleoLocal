package pe.edu.appempleoslocal.Models.Repositories;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import pe.edu.appempleoslocal.Network.ApiClient;
import pe.edu.appempleoslocal.Network.ApiService;
import pe.edu.appempleoslocal.Network.Dto.LoginRequest;
import pe.edu.appempleoslocal.Network.Dto.LoginResponse;
import pe.edu.appempleoslocal.Network.Dto.RegistroPostulanteRequest;
import pe.edu.appempleoslocal.Utils.AppExecutors;
import pe.edu.appempleoslocal.Utils.Result;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthRepositorio {

    private static AuthRepositorio instancia = null;
    private final ApiService apiService;
    private final AppExecutors appExecutors;

    public static AuthRepositorio obtenerInstancia() {
        if (instancia == null) {
            instancia = new AuthRepositorio();
        }
        return instancia;
    }

    private AuthRepositorio() {
        this.apiService = ApiClient.getApiService();
        this.appExecutors = AppExecutors.obtenerInstancia();
    }

    public LiveData<Result<LoginResponse>> login(String email, String password) {
        MutableLiveData<Result<LoginResponse>> liveData = new MutableLiveData<>();
        liveData.setValue(Result.loading());

        appExecutors.ejecutarEnNetworkIO(() -> {
            apiService.login(new LoginRequest(email, password)).enqueue(new Callback<LoginResponse>() {
                @Override
                public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        liveData.postValue(Result.success(response.body()));
                    } else {
                        liveData.postValue(Result.error("Credenciales inválidas o error de servidor"));
                    }
                }
                @Override
                public void onFailure(Call<LoginResponse> call, Throwable t) {
                    liveData.postValue(Result.error("Error de conexión: " + (t.getMessage() != null ? t.getMessage() : "Desconocido")));
                }
            });
        });
        return liveData;
    }

    public LiveData<Result<LoginResponse>> registroPostulante(Context context, RegistroPostulanteRequest request, Uri pdfUri) {
        MutableLiveData<Result<LoginResponse>> liveData = new MutableLiveData<>();
        liveData.setValue(Result.loading());

        appExecutors.ejecutarEnNetworkIO(() -> {
            try {
                // Crear RequestBody para cada campo de texto
                RequestBody nombre = createPart(request.getNombre());
                RequestBody apellido = createPart(request.getApellido());
                RequestBody email = createPart(request.getEmail());
                RequestBody password = createPart(request.getPassword());
                RequestBody tipoDoc = createPart(request.getTipoDocumento());
                RequestBody numDoc = createPart(request.getNumeroDocumento());
                RequestBody fechaNac = createPart(request.getFechaNacimiento());
                RequestBody tel = createPart(request.getTelefono());
                RequestBody depto = createPart(request.getDepartamento());
                RequestBody prov = createPart(request.getProvincia());
                RequestBody dist = createPart(request.getDistrito());
                RequestBody lat = createPart(request.getLatitud() != null ? String.valueOf(request.getLatitud()) : null);
                RequestBody lon = createPart(request.getLongitud() != null ? String.valueOf(request.getLongitud()) : null);

                // Formatear habilidades como string separado por comas
                String habsIds = "";
                if (request.getHabilidadesIds() != null && request.getHabilidadesIds().length > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < request.getHabilidadesIds().length; i++) {
                        sb.append(request.getHabilidadesIds()[i]);
                        if (i < request.getHabilidadesIds().length - 1) sb.append(",");
                    }
                    habsIds = sb.toString();
                }
                RequestBody habs = createPart(habsIds);

                // Manejar archivo CV opcional
                MultipartBody.Part filePart = null;
                if (pdfUri != null) {
                    try {
                        File file = getFileFromUri(context, pdfUri);
                        if (file != null && file.exists()) {
                            RequestBody fileBody = RequestBody.create(MediaType.parse("application/pdf"), file);
                            filePart = MultipartBody.Part.createFormData("ArchivoCV", file.getName(), fileBody);
                        }
                    } catch (Exception e) {
                        Log.e("AuthRepositorio", "Error procesando PDF", e);
                    }
                }

                // Llamar a la API
                apiService.registroPostulante(nombre, apellido, email, password, tipoDoc, numDoc, fechaNac,
                        tel, depto, prov, dist, lat, lon, habs, filePart).enqueue(new Callback<LoginResponse>() {
                    @Override
                    public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            liveData.postValue(Result.success(response.body()));
                        } else {
                            String msg = "Error en el registro: " + response.code();
                            try {
                                if (response.errorBody() != null) {
                                    msg += " - " + response.errorBody().string();
                                }
                            } catch (IOException ignored) {}
                            liveData.postValue(Result.error(msg));
                        }
                    }

                    @Override
                    public void onFailure(Call<LoginResponse> call, Throwable t) {
                        liveData.postValue(Result.error("Fallo de red: " + (t.getMessage() != null ? t.getMessage() : "Desconocido")));
                    }
                });

            } catch (Exception e) {
                Log.e("AuthRepositorio", "Error preparando petición", e);
                liveData.postValue(Result.error("Error al preparar la solicitud: " + e.getMessage()));
            }
        });

        return liveData;
    }

    private RequestBody createPart(String value) {
        if (value == null) value = "";
        return RequestBody.create(MediaType.parse("text/plain"), value);
    }

    private File getFileFromUri(Context context, Uri uri) throws IOException {
        InputStream inputStream = context.getContentResolver().openInputStream(uri);
        if (inputStream == null) return null;
        
        File file = new File(context.getCacheDir(), "temp_cv_upload.pdf");
        FileOutputStream outputStream = new FileOutputStream(file);
        byte[] buffer = new byte[4096];
        int length;
        while ((length = inputStream.read(buffer)) > 0) {
            outputStream.write(buffer, 0, length);
        }
        outputStream.close();
        inputStream.close();
        return file;
    }
}
