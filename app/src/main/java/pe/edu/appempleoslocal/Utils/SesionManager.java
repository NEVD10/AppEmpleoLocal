package pe.edu.appempleoslocal.Utils;

import com.google.gson.Gson;
import pe.edu.appempleoslocal.Models.Entities.Usuario;

/**
 * Singleton que mantiene la sesión actual del usuario en memoria.
 * Almacena el usuario autenticado, el token JWT y el rol.
 * Proporciona métodos para login, logout y validación de sesión.
 */
public class SesionManager {

    private static SesionManager instancia = null;
    private static final Object LOCK = new Object();

    private Usuario usuarioActual = null;
    private String tokenJWT = null;
    private String rol = null;

    // ==================== SINGLETON ====================

    /**
     * Obtiene la instancia singleton de SesionManager.
     *
     * @return Instancia de SesionManager
     */
    public static SesionManager obtenerInstancia() {
        if (instancia == null) {
            synchronized (LOCK) {
                if (instancia == null) {
                    instancia = new SesionManager();
                }
            }
        }
        return instancia;
    }

    /**
     * Constructor privado.
     */
    private SesionManager() {
    }

    // ==================== MÉTODOS DE SESIÓN ====================

    /**
     * Establece la sesión del usuario después de un login exitoso.
     *
     * @param usuario Usuario autenticado
     * @param token Token JWT de autenticación
     * @param rol Rol del usuario (POSTULANTE, EMPRESA, ADMIN)
     */
    public static void establecerSesion(Usuario usuario, String token, String rol) {
        SesionManager manager = obtenerInstancia();
        manager.usuarioActual = usuario;
        manager.tokenJWT = token;
        manager.rol = rol;
    }

    /**
     * Obtiene el usuario autenticado actualmente.
     *
     * @return Usuario actual o null si no hay sesión
     */
    public static Usuario obtenerUsuarioActual() {
        return obtenerInstancia().usuarioActual;
    }

    /**
     * Obtiene el token JWT de la sesión actual.
     *
     * @return Token JWT o null si no hay sesión
     */
    public static String obtenerToken() {
        return obtenerInstancia().tokenJWT;
    }

    /**
     * Obtiene el rol del usuario actual.
     *
     * @return Rol (POSTULANTE, EMPRESA, ADMIN) o null si no hay sesión
     */
    public static String obtenerRol() {
        return obtenerInstancia().rol;
    }

    /**
     * Obtiene el ID del usuario actual.
     *
     * @return ID del usuario o null si no hay sesión
     */
    public static Integer obtenerIdUsuario() {
        Usuario usuario = obtenerUsuarioActual();
        return usuario != null ? usuario.getId() : null;
    }

    /**
     * Obtiene el email del usuario actual.
     *
     * @return Email del usuario o null si no hay sesión
     */
    public static String obtenerEmailUsuario() {
        Usuario usuario = obtenerUsuarioActual();
        return usuario != null ? usuario.getEmail() : null;
    }

    /**
     * Verifica si hay una sesión activa.
     * Una sesión es válida si hay usuario y token.
     *
     * @return true si hay un usuario y token válido, false en caso contrario
     */
    public static boolean haySesionActiva() {
        SesionManager manager = obtenerInstancia();
        return manager.usuarioActual != null &&
               manager.tokenJWT != null &&
               !manager.tokenJWT.isEmpty();
    }

    /**
     * Verifica si el usuario es postulante.
     *
     * @return true si el rol es POSTULANTE, false en caso contrario
     */
    public static boolean esPostulante() {
        String rol = obtenerRol();
        return rol != null && rol.equals(Constantes.ROL_POSTULANTE);
    }

    /**
     * Verifica si el usuario es empresa.
     *
     * @return true si el rol es EMPRESA, false en caso contrario
     */
    public static boolean esEmpresa() {
        String rol = obtenerRol();
        return rol != null && rol.equals(Constantes.ROL_EMPRESA);
    }

    /**
     * Verifica si el usuario es admin.
     *
     * @return true si el rol es ADMIN, false en caso contrario
     */
    public static boolean esAdmin() {
        String rol = obtenerRol();
        return rol != null && rol.equals(Constantes.ROL_ADMIN);
    }

    /**
     * Cierra la sesión del usuario actual.
     * Limpia todos los datos almacenados en memoria.
     */
    public static void cerrarSesion() {
        SesionManager manager = obtenerInstancia();
        manager.usuarioActual = null;
        manager.tokenJWT = null;
        manager.rol = null;
    }

    /**
     * Actualiza el usuario actual (ej. después de editar perfil).
     *
     * @param usuario Usuario actualizado
     */
    public static void actualizarUsuario(Usuario usuario) {
        obtenerInstancia().usuarioActual = usuario;
    }

    /**
     * Actualiza el token JWT (ej. cuando se refresca).
     *
     * @param token Nuevo token JWT
     */
    public static void actualizarToken(String token) {
        obtenerInstancia().tokenJWT = token;
    }

    /**
     * Actualiza el rol del usuario.
     *
     * @param nuevoRol Nuevo rol
     */
    public static void actualizarRol(String nuevoRol) {
        obtenerInstancia().rol = nuevoRol;
    }

    /**
     * Obtiene el usuario actual serializado como JSON.
     * Útil para guardar en preferencias.
     *
     * @return JSON del usuario o null si no hay sesión
     */
    public static String obtenerUsuarioComoJson() {
        Usuario usuario = obtenerUsuarioActual();
        if (usuario != null) {
            return new Gson().toJson(usuario);
        }
        return null;
    }

    /**
     * Restaura la sesión desde una cadena JSON.
     * Útil para recuperar la sesión desde preferencias.
     *
     * @param usuarioJson JSON del usuario
     * @param token Token JWT
     * @param rol Rol del usuario
     */
    public static void restaurarSesionDesdeJson(String usuarioJson, String token, String rol) {
        try {
            if (usuarioJson != null && !usuarioJson.isEmpty()) {
                Usuario usuario = new Gson().fromJson(usuarioJson, Usuario.class);
                establecerSesion(usuario, token, rol);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Invalida la sesión actual (sin borrar datos, solo marca como expirada).
     * Se usa cuando el token ha expirado.
     */
    public static void invalidarSesion() {
        SesionManager manager = obtenerInstancia();
        manager.tokenJWT = null;
    }

    /**
     * Verifica si la sesión está válida en base a la presencia de token.
     *
     * @return true si hay token válido, false en caso contrario
     */
    public static boolean esSesionValida() {
        String token = obtenerToken();
        return token != null && !token.isEmpty();
    }

    @Override
    public String toString() {
        return "SesionManager{" +
                "usuarioId=" + obtenerIdUsuario() +
                ", email='" + obtenerEmailUsuario() + '\'' +
                ", rol='" + obtenerRol() + '\'' +
                ", tokenPresente=" + esSesionValida() +
                '}';
    }
}

