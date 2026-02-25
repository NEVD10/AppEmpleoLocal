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

/**
 * Activity de inicio de sesión (LoginActivity).
 */
public class LoginActivity extends AppCompatActivity {

    private EditText editTextEmail;
    private EditText editTextPassword;
    private MaterialButton buttonLogin;
    private MaterialButton buttonGoogle;
    private TextView textViewForgotPassword;
    private TextView textViewSignup;
    private ProgressBar progressBarLogin;

    private AuthRepositorio authRepositorio;
    private PreferenciasManager preferenciasManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();

        authRepositorio = AuthRepositorio.obtenerInstancia();
        preferenciasManager = PreferenciasManager.obtenerInstancia(this);

        if (preferenciasManager.haySesionActiva()) {
            redirigirAlDashboard(preferenciasManager.obtenerRol());
            finish();
            return;
        }

        String ultimoEmail = preferenciasManager.obtenerUltimoUsuario();
        if (ultimoEmail != null && !ultimoEmail.isEmpty()) {
            editTextEmail.setText(ultimoEmail);
        }

        setupListeners();
    }

    private void initViews() {
        editTextEmail = findViewById(R.id.edit_text_email);
        editTextPassword = findViewById(R.id.edit_text_password);
        buttonLogin = findViewById(R.id.button_login);
        buttonGoogle = findViewById(R.id.button_google);
        textViewForgotPassword = findViewById(R.id.text_view_forgot_password);
        textViewSignup = findViewById(R.id.text_view_signup);
        progressBarLogin = findViewById(R.id.progress_bar_login);
    }

    private void setupListeners() {
        buttonLogin.setOnClickListener(v -> realizarLogin());
        buttonGoogle.setOnClickListener(v -> iniciarLoginConGoogle());
        textViewForgotPassword.setOnClickListener(v -> irARecuperarContrasena());
        textViewSignup.setOnClickListener(v -> irASeleccionRol());

        editTextPassword.setOnEditorActionListener((v, actionId, event) -> {
            realizarLogin();
            return true;
        });
    }

    private void realizarLogin() {
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString();

        String errorEmail = Validadores.obtenerErrorEmail(email);
        if (errorEmail != null) {
            mostrarError(errorEmail);
            editTextEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            mostrarError(getString(R.string.error_contrasena_vacia));
            editTextPassword.requestFocus();
            return;
        }

        preferenciasManager.guardarUltimoUsuario(email);
        mostrarLoading(true);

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

    private void manejarLoginExitoso(LoginResponse loginResponse) {
        mostrarLoading(false);

        if (loginResponse == null || loginResponse.getToken() == null || loginResponse.getUsuarioData() == null) {
            mostrarError(getString(R.string.error_respuesta_invalida));
            return;
        }

        Usuario usuario = loginResponse.getUsuarioData().getUsuarioBase();
        String token = loginResponse.getToken();
        String rol = (usuario != null) ? usuario.getRol() : null;

        if (usuario == null || rol == null) {
            mostrarError(getString(R.string.error_datos_incompletos));
            return;
        }

        SesionManager.establecerSesion(usuario, token, rol);

        preferenciasManager.guardarToken(token);
        preferenciasManager.guardarRol(rol);
        preferenciasManager.guardarUsuarioObjeto(usuario.toString());

        mostrarMensajeExito(getString(R.string.login_bienvenido_usuario, usuario.getEmail()));

        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(
                () -> redirigirAlDashboard(rol),
                1500
        );
    }

    private void manejarErrorLogin(String mensaje) {
        mostrarLoading(false);
        String mensajeFinal = mensaje != null && !mensaje.isEmpty()
            ? mensaje
            : getString(R.string.error_login_generico);
        mostrarError(mensajeFinal);
    }

    private void redirigirAlDashboard(String rol) {
        if (rol != null && rol.equalsIgnoreCase("Postulante")) {
            Intent intent = new Intent(this, pe.edu.appempleoslocal.Controllers.Postulante.DashboardPostulanteActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        } else {
            mostrarMensaje("Redirección a dashboard - En desarrollo");
        }
    }

    private void irASeleccionRol() {
        Intent intent = new Intent(this, SeleccionRolActivity.class);
        startActivity(intent);
    }

    private void irARecuperarContrasena() {
        mostrarMensaje("Ir a Recuperar Contraseña - En desarrollo");
    }

    private void iniciarLoginConGoogle() {
        mostrarMensaje(getString(R.string.login_google_desarrollo));
    }

    private void mostrarLoading(boolean mostrar) {
        progressBarLogin.setVisibility(mostrar ? View.VISIBLE : View.GONE);
        buttonLogin.setEnabled(!mostrar);
        buttonGoogle.setEnabled(!mostrar);
        editTextEmail.setEnabled(!mostrar);
        editTextPassword.setEnabled(!mostrar);
    }

    private void mostrarMensajeExito(String mensaje) {
        Snackbar snackbar = Snackbar.make(findViewById(android.R.id.content), mensaje, Snackbar.LENGTH_SHORT);
        snackbar.setBackgroundTint(getColor(R.color.blue_500));
        snackbar.show();
    }

    private void mostrarMensaje(String mensaje) {
        Snackbar.make(findViewById(android.R.id.content), mensaje, Snackbar.LENGTH_SHORT).show();
    }

    private void mostrarError(String mensaje) {
        Snackbar snackbar = Snackbar.make(findViewById(android.R.id.content), mensaje, Snackbar.LENGTH_LONG);
        snackbar.setBackgroundTint(getColor(android.R.color.holo_red_dark));
        snackbar.show();
    }
}
