package pe.edu.appempleoslocal.Controllers.Auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;
import pe.edu.appempleoslocal.Models.Entities.Usuario;
import pe.edu.appempleoslocal.Models.Repositories.AuthRepositorio;
import pe.edu.appempleoslocal.Network.Dto.LoginResponse;
import pe.edu.appempleoslocal.R;
import pe.edu.appempleoslocal.Utils.Constantes;
import pe.edu.appempleoslocal.Utils.PreferenciasManager;
import pe.edu.appempleoslocal.Utils.SesionManager;
import pe.edu.appempleoslocal.Utils.Validadores;
// import pe.edu.appempleoslocal.Controllers.Empresa.DashboardEmpresaActivity; // TODO: Crear clase
// import pe.edu.appempleoslocal.Controllers.Postulante.DashboardPostulanteActivity; // TODO: Crear clase
// import pe.edu.appempleoslocal.Utils.Result; // No se usa directamente

/**
 * Activity de inicio de sesión (LoginActivity).
 * Primera pantalla de la aplicación EmpleoLocal.
 *
 * Permite a usuarios existentes autenticarse con email y contraseña.
 * Proporciona opciones para:
 * - Recuperar contraseña
 * - Registrarse como nuevo usuario
 * - Iniciar sesión con Google (placeholder)
 */
public class LoginActivity extends AppCompatActivity {

    // ==================== VISTAS ====================

    private EditText editTextEmail;
    private EditText editTextPassword;
    private MaterialButton buttonLogin;
    private MaterialButton buttonGoogle;
    private TextView textViewForgotPassword;
    private TextView textViewSignup;
    private ProgressBar progressBarLogin;

    // ==================== VARIABLES ====================

    private AuthRepositorio authRepositorio;
    private PreferenciasManager preferenciasManager;

    // ==================== LIFECYCLE ====================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inicializar vistas
        initViews();

        // Inicializar repositorios y managers
        authRepositorio = AuthRepositorio.obtenerInstancia();
        preferenciasManager = PreferenciasManager.obtenerInstancia(this);

        // Verificar si ya hay sesión activa
        if (preferenciasManager.haySesionActiva()) {
            redirigirAlDashboard(preferenciasManager.obtenerRol());
            finish();
            return;
        }

        // Recuperar último email si existe
        String ultimoEmail = preferenciasManager.obtenerUltimoUsuario();
        if (ultimoEmail != null && !ultimoEmail.isEmpty()) {
            editTextEmail.setText(ultimoEmail);
        }

        // Establecer listeners
        setupListeners();
    }

    // ==================== INICIALIZACIÓN ====================

    /**
     * Inicializa referencias a las vistas del layout.
     */
    private void initViews() {
        editTextEmail = findViewById(R.id.edit_text_email);
        editTextPassword = findViewById(R.id.edit_text_password);
        buttonLogin = findViewById(R.id.button_login);
        buttonGoogle = findViewById(R.id.button_google);
        textViewForgotPassword = findViewById(R.id.text_view_forgot_password);
        textViewSignup = findViewById(R.id.text_view_signup);
        progressBarLogin = findViewById(R.id.progress_bar_login);
    }

    /**
     * Configura los listeners de los botones y enlaces.
     */
    private void setupListeners() {
        // Botón Iniciar Sesión
        buttonLogin.setOnClickListener(v -> realizarLogin());

        // Botón Google Sign-In
        buttonGoogle.setOnClickListener(v -> iniciarLoginConGoogle());

        // Enlace Olvidé Contraseña
        textViewForgotPassword.setOnClickListener(v -> irARecuperarContrasena());

        // Enlace Regístrate
        textViewSignup.setOnClickListener(v -> irASeleccionRol());

        // Permitir envío con Enter en el campo de contraseña
        editTextPassword.setOnEditorActionListener((v, actionId, event) -> {
            realizarLogin();
            return true;
        });
    }

    // ==================== MÉTODOS DE LOGIN ====================

    /**
     * Realiza la validación de campos y ejecuta el login.
     * Valida usando la clase Validadores.
     */
    private void realizarLogin() {
        // Obtener valores
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString();

        // Validar email
        String errorEmail = Validadores.obtenerErrorEmail(email);
        if (errorEmail != null) {
            mostrarError(errorEmail);
            editTextEmail.requestFocus();
            return;
        }

        // Validar contraseña
        if (password.isEmpty()) {
            mostrarError(getString(R.string.error_contrasena_vacia));
            editTextPassword.requestFocus();
            return;
        }

        // Guardar email para próxima vez
        preferenciasManager.guardarUltimoUsuario(email);

        // Mostrar loading
        mostrarLoading(true);

        // Llamar al repositorio
        authRepositorio.login(email, password)
                .observe(this, result -> {
                    if (result == null) return;

                    if (result.isSuccess()) {
                        manejarLoginExitoso(result.getData());
                    } else if (result.isError()) {
                        manejarErrorLogin(result.getMensaje());
                    }
                });
    }

    /**
     * Maneja el login exitoso.
     * Guarda la sesión y redirige al dashboard apropiado.
     *
     * @param loginResponse Respuesta del servidor con token y usuario
     */
    private void manejarLoginExitoso(LoginResponse loginResponse) {
        mostrarLoading(false);

        if (loginResponse == null || loginResponse.getToken() == null) {
            mostrarError(getString(R.string.error_respuesta_invalida));
            return;
        }

        // Obtener datos
        Usuario usuario = loginResponse.getUsuario();
        String token = loginResponse.getToken();
        String rol = loginResponse.getRol();

        if (usuario == null || rol == null) {
            mostrarError(getString(R.string.error_datos_incompletos));
            return;
        }

        // Guardar en sesión (memoria)
        SesionManager.establecerSesion(usuario, token, rol);

        // Guardar en preferencias (persistencia)
        preferenciasManager.guardarToken(token);
        preferenciasManager.guardarRol(rol);
        preferenciasManager.guardarUsuarioObjeto(usuario.toString());

        // Mostrar éxito
        mostrarMensajeExito(getString(R.string.login_bienvenido_usuario, usuario.getEmail()));

        // Redirigir según rol (con delay para que se vea el snackbar)
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(
                () -> redirigirAlDashboard(rol),
                1500
        );
    }

    /**
     * Maneja errores durante el login.
     *
     * @param mensaje Mensaje de error
     */
    private void manejarErrorLogin(String mensaje) {
        mostrarLoading(false);
        String mensajeFinal = mensaje != null && !mensaje.isEmpty()
            ? mensaje
            : getString(R.string.error_login_generico);
        mostrarError(mensajeFinal);
    }

    // ==================== NAVEGACIÓN ====================

    /**
     * Redirige al dashboard según el rol del usuario.
     *
     * @param rol Rol del usuario (POSTULANTE, EMPRESA, ADMIN)
     */
    /*
    private void redirigirAlDashboard(String rol) {
        Intent intent;

        if (rol != null) {
            switch (rol) {
                case Constantes.ROL_POSTULANTE:
                    intent = new Intent(this, DashboardPostulanteActivity.class);
                    break;
                case Constantes.ROL_EMPRESA:
                    intent = new Intent(this, DashboardEmpresaActivity.class);
                    break;
                case Constantes.ROL_ADMIN:
                    intent = new Intent(this, DashboardPostulanteActivity.class);
                    break;
                default:
                    intent = new Intent(this, DashboardPostulanteActivity.class);
            }
        } else {
            intent = new Intent(this, DashboardPostulanteActivity.class);
        }

        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
    */

    /**
     * Redirige al dashboard (versión temporal).
     * TODO: Descomentar cuando se creen DashboardPostulanteActivity y DashboardEmpresaActivity
     *
     * @param rol Rol del usuario
     */
    private void redirigirAlDashboard(String rol) {
        // TODO: Implementar redirección según rol
        mostrarMensaje("Redirección a dashboard - En desarrollo");
        // Por ahora solo mostrar un mensaje
    }

    /**
     * Navega a SeleccionRolActivity para registro.
     */
    private void irASeleccionRol() {
        // TODO: Crear SeleccionRolActivity
        mostrarMensaje("Ir a Selección de Rol - En desarrollo");
        // Intent intent = new Intent(this, SeleccionRolActivity.class);
        // startActivity(intent);
    }

    /**
     * Navega a RecuperarContrasenaActivity.
     */
    private void irARecuperarContrasena() {
        // TODO: Crear RecuperarContrasenaActivity
        mostrarMensaje("Ir a Recuperar Contraseña - En desarrollo");
        // Intent intent = new Intent(this, RecuperarContrasenaActivity.class);
        // startActivity(intent);
    }

    // ==================== GOOGLE SIGN-IN ====================

    /**
     * Inicia el flujo de Google Sign-In.
     * Placeholder para futura implementación con GoogleSignInClient.
     */
    private void iniciarLoginConGoogle() {
        mostrarMensaje(getString(R.string.login_google_desarrollo));
    }

    // ==================== MÉTODOS AUXILIARES ====================

    /**
     * Muestra u oculta el indicador de carga.
     * También habilita/deshabilita los controles principales.
     *
     * @param mostrar true para mostrar, false para ocultar
     */
    private void mostrarLoading(boolean mostrar) {
        progressBarLogin.setVisibility(mostrar ? View.VISIBLE : View.GONE);
        buttonLogin.setEnabled(!mostrar);
        buttonGoogle.setEnabled(!mostrar);
        editTextEmail.setEnabled(!mostrar);
        editTextPassword.setEnabled(!mostrar);
    }

    /**
     * Muestra un mensaje de éxito con Snackbar verde.
     *
     * @param mensaje Mensaje a mostrar
     */
    private void mostrarMensajeExito(String mensaje) {
        Snackbar snackbar = Snackbar.make(
                findViewById(android.R.id.content),
                mensaje,
                Snackbar.LENGTH_SHORT
        );
        snackbar.setBackgroundTint(getColor(R.color.md_theme_primary));
        snackbar.show();
    }

    /**
     * Muestra un mensaje genérico con Snackbar.
     *
     * @param mensaje Mensaje a mostrar
     */
    private void mostrarMensaje(String mensaje) {
        Snackbar.make(
                findViewById(android.R.id.content),
                mensaje,
                Snackbar.LENGTH_SHORT
        ).show();
    }

    /**
     * Muestra un mensaje de error con Snackbar rojo.
     *
     * @param mensaje Mensaje de error
     */
    private void mostrarError(String mensaje) {
        Snackbar snackbar = Snackbar.make(
                findViewById(android.R.id.content),
                mensaje,
                Snackbar.LENGTH_LONG
        );
        snackbar.setBackgroundTint(getColor(android.R.color.holo_red_dark));
        snackbar.show();
    }

    @Override
    public String toString() {
        return "LoginActivity";
    }
}



