package pe.edu.appempleoslocal.Network;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import pe.edu.appempleoslocal.Utils.Constantes;
import java.util.concurrent.TimeUnit;

/**
 * Cliente Retrofit singleton para comunicación con la API REST en C#.
 * Configura interceptores, convertidores y timeout.
 */
public class ApiClient {

    private static Retrofit retrofit = null;
    private static final Object LOCK = new Object();

    /**
     * Obtiene la instancia de Retrofit.
     * Implementa patrón singleton con sincronización thread-safe.
     *
     * @return Instancia de Retrofit configurada
     */
    public static Retrofit getRetrofitInstance() {
        if (retrofit == null) {
            synchronized (LOCK) {
                if (retrofit == null) {
                    retrofit = new Retrofit.Builder()
                            .baseUrl(Constantes.BASE_URL)
                            .client(getOkHttpClient())
                            .addConverterFactory(GsonConverterFactory.create(createGson()))
                            .build();
                }
            }
        }
        return retrofit;
    }

    /**
     * Obtiene la instancia de OkHttpClient configurado con interceptores y timeouts.
     *
     * @return OkHttpClient configurado
     */
    private static OkHttpClient getOkHttpClient() {
        OkHttpClient.Builder httpClient = new OkHttpClient.Builder();

        // Configurar timeouts
        httpClient.connectTimeout(Constantes.CONNECT_TIMEOUT, TimeUnit.SECONDS);
        httpClient.readTimeout(Constantes.READ_TIMEOUT, TimeUnit.SECONDS);
        httpClient.writeTimeout(Constantes.WRITE_TIMEOUT, TimeUnit.SECONDS);

        // Agregar interceptor de logging (solo en modo debug)
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        httpClient.addInterceptor(loggingInterceptor);

        // Agregar interceptor de autenticación (para agregar token JWT)
        httpClient.addInterceptor(new AuthInterceptor());

        return httpClient.build();
    }

    /**
     * Crea instancia de Gson con configuraciones personalizadas.
     *
     * @return Gson configurado
     */
    private static Gson createGson() {
        return new GsonBuilder()
                .setLenient()
                .create();
    }

    /**
     * Obtiene la instancia del servicio API.
     *
     * @return Instancia de ApiService
     */
    public static ApiService getApiService() {
        return getRetrofitInstance().create(ApiService.class);
    }

    /**
     * Reinicia la instancia de Retrofit (útil para cambiar tokens o configuraciones).
     */
    public static void resetInstance() {
        synchronized (LOCK) {
            retrofit = null;
        }
    }
}

