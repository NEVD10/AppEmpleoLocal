package pe.edu.appempleoslocal.Controllers.Auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import pe.edu.appempleoslocal.R;
import pe.edu.appempleoslocal.Utils.Validadores;

public class RegistroPostulantePaso1Activity extends AppCompatActivity {

    private TextInputLayout tilNombre, tilApellido, tilEmail, tilPassword, tilConfirmPassword;
    private TextInputEditText etNombre, etApellido, etEmail, etPassword, etConfirmPassword;
    private Button btnSiguiente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_postulante_paso1);

        initViews();
        setupListeners();
    }

    private void initViews() {
        tilNombre = findViewById(R.id.tilNombre);
        tilApellido = findViewById(R.id.tilApellido);
        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        tilConfirmPassword = findViewById(R.id.tilConfirmPassword);

        etNombre = findViewById(R.id.etNombre);
        etApellido = findViewById(R.id.etApellido);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnSiguiente = findViewById(R.id.btnSiguiente);
    }

    private void setupListeners() {
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Watcher para habilitar botón
        TextWatcher commonWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                checkFormValidity();
            }
        };

        etNombre.addTextChangedListener(commonWatcher);
        etApellido.addTextChangedListener(commonWatcher);
        etEmail.addTextChangedListener(commonWatcher);
        etPassword.addTextChangedListener(commonWatcher);
        etConfirmPassword.addTextChangedListener(commonWatcher);

        // Validaciones al perder el foco para mostrar errores
        etNombre.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) validarNombre();
        });
        etApellido.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) validarApellido();
        });
        etEmail.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) validarEmail();
        });
        etPassword.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                validarPassword();
                validarConfirmPassword();
            }
        });
        etConfirmPassword.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) validarConfirmPassword();
        });

        btnSiguiente.setOnClickListener(v -> {
            if (validarTodo()) {
                Intent intent = new Intent(this, RegistroPostulantePaso2Activity.class);
                intent.putExtra("nombre", etNombre.getText().toString().trim());
                intent.putExtra("apellido", etApellido.getText().toString().trim());
                intent.putExtra("email", etEmail.getText().toString().trim());
                intent.putExtra("password", etPassword.getText().toString());
                startActivity(intent);
            }
        });
    }

    private void checkFormValidity() {
        String nombre = etNombre.getText().toString().trim();
        String apellido = etApellido.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();

        boolean esValido = !nombre.isEmpty() && nombre.length() >= 2 &&
                !apellido.isEmpty() && apellido.length() >= 2 &&
                Validadores.esEmailValido(email) &&
                Validadores.esContraseniaSegura(password) &&
                password.equals(confirmPassword);

        btnSiguiente.setEnabled(esValido);
    }

    private boolean validarNombre() {
        String nombre = etNombre.getText().toString().trim();
        if (nombre.isEmpty() || nombre.length() < 2) {
            tilNombre.setError("Mínimo 2 caracteres");
            return false;
        }
        tilNombre.setError(null);
        return true;
    }

    private boolean validarApellido() {
        String apellido = etApellido.getText().toString().trim();
        if (apellido.isEmpty() || apellido.length() < 2) {
            tilApellido.setError("Mínimo 2 caracteres");
            return false;
        }
        tilApellido.setError(null);
        return true;
    }

    private boolean validarEmail() {
        String email = etEmail.getText().toString().trim();
        if (!Validadores.esEmailValido(email)) {
            tilEmail.setError("Email inválido");
            return false;
        }
        tilEmail.setError(null);
        return true;
    }

    private boolean validarPassword() {
        String password = etPassword.getText().toString();
        String error = Validadores.obtenerErrorContrasenia(password);
        if (error != null) {
            tilPassword.setError(error);
            return false;
        }
        tilPassword.setError(null);
        return true;
    }

    private boolean validarConfirmPassword() {
        String password = etPassword.getText().toString();
        String confirm = etConfirmPassword.getText().toString();
        if (!password.equals(confirm)) {
            tilConfirmPassword.setError("No coinciden");
            return false;
        }
        tilConfirmPassword.setError(null);
        return true;
    }

    private boolean validarTodo() {
        boolean v1 = validarNombre();
        boolean v2 = validarApellido();
        boolean v3 = validarEmail();
        boolean v4 = validarPassword();
        boolean v5 = validarConfirmPassword();
        return v1 && v2 && v3 && v4 && v5;
    }
}
