package pe.edu.appempleoslocal.Utils;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Singleton que gestiona las preferencias del usuario usando SharedPreferences.
 * Proporciona métodos para guardar y recuperar datos persistentes de forma sincrónica.
 *
 * Nota: Para DataStore asincrónico, consulta la documentación de androidx.datastore
 */
public class PreferenciasManager {

    private static PreferenciasManager instancia = null;
    private static final Object LOCK = new Object();
    private static final String PREFS_NAME = "app_preferences";

    // Claves de preferencias
    private static final String PREF_TOKEN = "token_jwt";
    private static final String PREF_ROL = "rol_usuario";
    private static final String PREF_RADIO_BUSQUEDA = "radio_busqueda_km";
    private static final String PREF_ULTIMO_USUARIO = "ultimo_usuario_email";
    private static final String PREF_USUARIO_OBJETO = "usuario_objeto";
    private static final String PREF_TOKEN_FCM = "token_fcm";
    private static final String PREF_NOTIFICACIONES_HABILITADAS = "notificaciones_habilitadas";

    private Context context;
    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    /**
     * Obtiene la instancia singleton de PreferenciasManager.
     *
     * @param context Contexto de la aplicación
     * @return Instancia de PreferenciasManager
     */
    public static PreferenciasManager obtenerInstancia(Context context) {
        if (instancia == null) {
            synchronized (LOCK) {
                if (instancia == null) {
                    instancia = new PreferenciasManager(context);
                }
            }
        }
        return instancia;
    }

    /**
     * Constructor privado.
     *
     * @param context Contexto de la aplicación
     */
    private PreferenciasManager(Context context) {
        this.context = context.getApplicationContext();
        this.sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.editor = sharedPreferences.edit();
    }

    // ==================== MÉTODOS PARA TOKEN ====================

    /**
     * Guarda el token JWT de autenticación.
     *
     * @param token Token JWT a guardar
     */
    public void guardarToken(String token) {
        try {
            editor.putString(PREF_TOKEN, token).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Recupera el token JWT guardado.
     *
     * @return Token JWT o null si no existe
     */
    public String obtenerToken() {
        try {
            return sharedPreferences.getString(PREF_TOKEN, null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ==================== MÉTODOS PARA ROL ====================

    /**
     * Guarda el rol del usuario actual.
     *
     * @param rol Rol a guardar (POSTULANTE, EMPRESA, ADMIN)
     */
    public void guardarRol(String rol) {
        try {
            editor.putString(PREF_ROL, rol).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Recupera el rol del usuario actual.
     *
     * @return Rol del usuario o null si no existe
     */
    public String obtenerRol() {
        try {
            return sharedPreferences.getString(PREF_ROL, null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ==================== MÉTODOS PARA RADIO DE BÚSQUEDA ====================

    /**
     * Guarda el radio de búsqueda de ofertas.
     *
     * @param radioBusquedaKm Radio en kilómetros
     */
    public void guardarRadioBusqueda(int radioBusquedaKm) {
        try {
            editor.putInt(PREF_RADIO_BUSQUEDA, radioBusquedaKm).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Recupera el radio de búsqueda guardado.
     *
     * @return Radio en km o valor por defecto (5 km)
     */
    public int obtenerRadioBusqueda() {
        try {
            return sharedPreferences.getInt(PREF_RADIO_BUSQUEDA, 5); // 5 km por defecto
        } catch (Exception e) {
            e.printStackTrace();
            return 5;
        }
    }

    // ==================== MÉTODOS PARA ÚLTIMO USUARIO ====================

    /**
     * Guarda el email del último usuario que se logueó.
     *
     * @param email Email a guardar
     */
    public void guardarUltimoUsuario(String email) {
        try {
            editor.putString(PREF_ULTIMO_USUARIO, email).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Recupera el email del último usuario.
     *
     * @return Email del último usuario o null
     */
    public String obtenerUltimoUsuario() {
        try {
            return sharedPreferences.getString(PREF_ULTIMO_USUARIO, null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ==================== MÉTODOS PARA USUARIO OBJETO ====================

    /**
     * Guarda el objeto de usuario serializado como JSON.
     *
     * @param usuarioJson JSON del usuario
     */
    public void guardarUsuarioObjeto(String usuarioJson) {
        try {
            editor.putString(PREF_USUARIO_OBJETO, usuarioJson).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Recupera el objeto de usuario serializado.
     *
     * @return JSON del usuario o null
     */
    public String obtenerUsuarioObjeto() {
        try {
            return sharedPreferences.getString(PREF_USUARIO_OBJETO, null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ==================== MÉTODOS PARA TOKEN FCM ====================

    /**
     * Guarda el token de Firebase Cloud Messaging.
     *
     * @param tokenFcm Token FCM
     */
    public void guardarTokenFCM(String tokenFcm) {
        try {
            editor.putString(PREF_TOKEN_FCM, tokenFcm).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Recupera el token de Firebase Cloud Messaging.
     *
     * @return Token FCM o null
     */
    public String obtenerTokenFCM() {
        try {
            return sharedPreferences.getString(PREF_TOKEN_FCM, null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ==================== MÉTODOS PARA NOTIFICACIONES ====================

    /**
     * Guarda el estado de las notificaciones.
     *
     * @param habilitadas true si están habilitadas, false en caso contrario
     */
    public void guardarNotificacionesHabilitadas(boolean habilitadas) {
        try {
            editor.putBoolean(PREF_NOTIFICACIONES_HABILITADAS, habilitadas).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Verifica si las notificaciones están habilitadas.
     *
     * @return true si están habilitadas, false en caso contrario
     */
    public boolean obtenerNotificacionesHabilitadas() {
        try {
            return sharedPreferences.getBoolean(PREF_NOTIFICACIONES_HABILITADAS, true);
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    // ==================== MÉTODOS GENERALES ====================

    /**
     * Limpia todas las preferencias (para logout).
     */
    public void limpiarPreferencias() {
        try {
            editor.clear().apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Verifica si existe una sesión activa.
     *
     * @return true si hay token y rol, false en caso contrario
     */
    public boolean haySesionActiva() {
        String token = obtenerToken();
        String rol = obtenerRol();
        return token != null && !token.isEmpty() && rol != null && !rol.isEmpty();
    }

    /**
     * Obtiene un resumen del estado actual de las preferencias.
     *
     * @return String con información de depuración
     */
    public String obtenerResumenPreferencias() {
        return "PreferenciasManager{" +
                "haySesion=" + haySesionActiva() +
                ", rol='" + obtenerRol() + '\'' +
                ", radioBusqueda=" + obtenerRadioBusqueda() +
                ", ultimoUsuario='" + obtenerUltimoUsuario() + '\'' +
                ", notificacionesHabilitadas=" + obtenerNotificacionesHabilitadas() +
                '}';
    }
}

