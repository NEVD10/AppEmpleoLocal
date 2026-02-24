package pe.edu.appempleoslocal.Network;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import androidx.annotation.NonNull;
import pe.edu.appempleoslocal.Utils.SesionManager;

import java.io.IOException;

/**
 * Interceptor de autenticación para OkHttp.
 * Agrega el token JWT a todas las peticiones cuando está disponible.
 */
public class AuthInterceptor implements Interceptor {

    @NonNull
    @Override
    public Response intercept(@NonNull Chain chain) throws IOException {
        Request originalRequest = chain.request();

        // Obtener el token JWT del SesionManager
        String token = SesionManager.obtenerToken();

        // Si hay token, agregarlo al header Authorization
        if (token != null && !token.isEmpty()) {
            Request newRequest = originalRequest.newBuilder()
                    .header("Authorization", "Bearer " + token)
                    .header("Content-Type", "application/json")
                    .build();
            return chain.proceed(newRequest);
        }

        // Si no hay token, proceder con la petición original
        return chain.proceed(originalRequest);
    }
}

