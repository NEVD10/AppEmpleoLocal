package pe.edu.appempleoslocal.Utils;

/**
 * Clase de constantes globales de la aplicación.
 * Centraliza URLs, claves, códigos de estado y valores fijos.
 */
public class Constantes {

    // ==================== API REST ====================
    /**
     * URL base del servidor API en C#.
     * Para emulador de Android: http://10.0.2.2:5000/api/
     * Para dispositivo físico: reemplazar con la IP del servidor (ej. http://192.168.1.100:5000/api/)
     */
    public static final String BASE_URL = "http://10.0.2.2:5000/api/";

    // Timeouts (en segundos)
    public static final int CONNECT_TIMEOUT = 30;
    public static final int READ_TIMEOUT = 30;
    public static final int WRITE_TIMEOUT = 30;

    // ==================== GOOGLE MAPS ====================
    // La clave de API se define en strings.xml como google_maps_key
    public static final String PERMISSION_LOCATION = "android.permission.ACCESS_FINE_LOCATION";

    // ==================== GEOLOCALIZACIÓN ====================
    // Radio de búsqueda por defecto (en kilómetros)
    public static final int RADIO_BUSQUEDA_DEFECTO_KM = 5;

    // Máxima distancia para considerar una oferta como cercana (en km)
    public static final int DISTANCIA_MAXIMA_CERCANA_KM = 50;

    // Precisión mínima de ubicación (en metros)
    public static final int PRECISION_MINIMA_UBICACION = 100;

    // ==================== PREFERENCIAS ====================
    // Claves para DataStore/SharedPreferences
    public static final String PREF_TOKEN = "token_jwt";
    public static final String PREF_ROL = "rol_usuario"; // "POSTULANTE", "EMPRESA", "ADMIN"
    public static final String PREF_USUARIO_ID = "usuario_id";
    public static final String PREF_USUARIO_EMAIL = "usuario_email";
    public static final String PREF_USUARIO_OBJETO = "usuario_objeto"; // JSON del usuario
    public static final String PREF_RADIO_BUSQUEDA = "radio_busqueda_km";
    public static final String PREF_TOKEN_FCM = "token_fcm";
    public static final String PREF_NOTIFICACIONES_HABILITADAS = "notificaciones_habilitadas";
    public static final String PREF_ULTIMO_LOGIN = "ultimo_login";
    public static final String PREF_UBICACION_ULTIMA = "ubicacion_ultima"; // JSON con lat/lon

    // ==================== ROLES DE USUARIO ====================
    public static final String ROL_POSTULANTE = "POSTULANTE";
    public static final String ROL_EMPRESA = "EMPRESA";
    public static final String ROL_ADMIN = "ADMIN";

    // ==================== ESTADOS DE POSTULACIÓN ====================
    public static final String POSTULACION_ESTADO_ENVIADO = "ENVIADO";
    public static final String POSTULACION_ESTADO_EN_REVISION = "EN_REVISION";
    public static final String POSTULACION_ESTADO_ENTREVISTA = "ENTREVISTA";
    public static final String POSTULACION_ESTADO_SELECCIONADO = "SELECCIONADO";
    public static final String POSTULACION_ESTADO_RECHAZADO = "RECHAZADO";

    // ==================== ESTADOS DE OFERTA ====================
    public static final String OFERTA_ESTADO_ACTIVA = "ACTIVA";
    public static final String OFERTA_ESTADO_FINALIZADA = "FINALIZADA";
    public static final String OFERTA_ESTADO_BORRADOR = "BORRADOR";

    // ==================== TIPOS DE NOTIFICACIÓN ====================
    public static final String NOTIFICACION_TIPO_PROXIMIDAD = "PROXIMIDAD"; // Oferta cercana
    public static final String NOTIFICACION_TIPO_POSTULACION = "POSTULACION"; // Actualización de postulación
    public static final String NOTIFICACION_TIPO_EVENTO = "EVENTO"; // Feria laboral cercana
    public static final String NOTIFICACION_TIPO_GENERAL = "GENERAL"; // Mensajes generales

    // ==================== TIPOS DE DOCUMENTO ====================
    public static final String TIPO_DOCUMENTO_DNI = "DNI";
    public static final String TIPO_DOCUMENTO_PASAPORTE = "PASAPORTE";
    public static final String TIPO_DOCUMENTO_CARNET_EXTRANGERIA = "CARNET_EXTRANGERIA";

    // ==================== NIVELES EDUCATIVOS ====================
    public static final String EDUCACION_SECUNDARIA = "SECUNDARIA";
    public static final String EDUCACION_TECNICA = "TECNICA";
    public static final String EDUCACION_BACHILLER = "BACHILLER";
    public static final String EDUCACION_LICENCIATURA = "LICENCIATURA";
    public static final String EDUCACION_MAESTRIA = "MAESTRIA";
    public static final String EDUCACION_DOCTORADO = "DOCTORADO";

    // ==================== MODALIDADES DE TRABAJO ====================
    public static final String MODALIDAD_PRESENCIAL = "PRESENCIAL";
    public static final String MODALIDAD_REMOTO = "REMOTO";
    public static final String MODALIDAD_HIBRIDA = "HIBRIDA";

    // ==================== JORNADAS DE TRABAJO ====================
    public static final String JORNADA_COMPLETA = "COMPLETA";
    public static final String JORNADA_MEDIA = "MEDIA";
    public static final String JORNADA_PRACTICA = "PRACTICA";

    // ==================== TIPOS DE HABILIDADES ====================
    public static final String HABILIDAD_TIPO_HARD = "HARD"; // Técnicas
    public static final String HABILIDAD_TIPO_SOFT = "SOFT"; // Blandas

    // ==================== TAMAÑO DE EMPRESA ====================
    public static final String EMPRESA_TAMANO_PEQUENA = "PEQUENA";
    public static final String EMPRESA_TAMANO_MEDIANA = "MEDIANA";
    public static final String EMPRESA_TAMANO_GRANDE = "GRANDE";

    // ==================== CÓDIGOS DE HTTP (para errores específicos) ====================
    public static final int HTTP_UNAUTHORIZED = 401;
    public static final int HTTP_FORBIDDEN = 403;
    public static final int HTTP_NOT_FOUND = 404;
    public static final int HTTP_CONFLICT = 409; // Email o RUC duplicado
    public static final int HTTP_UNPROCESSABLE_ENTITY = 422; // Error de validación

    // ==================== MENSAJES GENERALES ====================
    public static final String MENSAJE_ERROR_CONEXION = "Error de conexión. Por favor, verifica tu conexión a internet.";
    public static final String MENSAJE_ERROR_SERVIDOR = "Error del servidor. Intenta más tarde.";
    public static final String MENSAJE_SESION_EXPIRADA = "Tu sesión ha expirado. Por favor, inicia sesión nuevamente.";
    public static final String MENSAJE_CARGANDO = "Cargando...";

    // ==================== PATRONES DE VALIDACIÓN ====================
    public static final String PATRON_EMAIL = "^[A-Za-z0-9+_.-]+@(.+)$";
    public static final String PATRON_TELEFONO = "^[0-9]{9}$"; // Perú: 9 dígitos
    public static final String PATRON_DNI = "^[0-9]{8}$"; // DNI: 8 dígitos
    public static final String PATRON_RUC = "^[0-9]{11}$"; // RUC: 11 dígitos
    public static final String PATRON_URL = "^(https?://)?([\\da-z\\.-]+)\\.([a-z\\.]{2,6})([/\\w \\.-]*)*/?$";

    // ==================== TAMAÑOS DE ARCHIVO ====================
    public static final int TAMANIO_MAX_CV_MB = 5; // 5 MB
    public static final int TAMANIO_MAX_FOTO_MB = 2; // 2 MB
    public static final long TAMANIO_MAX_CV_BYTES = TAMANIO_MAX_CV_MB * 1024 * 1024;
    public static final long TAMANIO_MAX_FOTO_BYTES = TAMANIO_MAX_FOTO_MB * 1024 * 1024;

    // ==================== FORMATO DE FECHAS ====================
    public static final String FORMATO_FECHA = "dd/MM/yyyy";
    public static final String FORMATO_FECHA_HORA = "dd/MM/yyyy HH:mm";
    public static final String FORMATO_FECHA_ISO = "yyyy-MM-dd'T'HH:mm:ss";

    // ==================== OTROS ====================
    // Duración de animaciones (en milisegundos)
    public static final int DURACION_ANIMACION_CORTA = 300;
    public static final int DURACION_ANIMACION_NORMAL = 500;

    // Duración del Snackbar (en milisegundos)
    public static final int DURACION_SNACKBAR_CORTO = 2000;
    public static final int DURACION_SNACKBAR_LARGO = 4000;

    // Constructor privado para evitar instanciación
    private Constantes() {
        throw new AssertionError("No se puede instanciar la clase Constantes");
    }
}

