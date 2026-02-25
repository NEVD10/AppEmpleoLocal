package pe.edu.appempleoslocal.Controllers.Auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.card.MaterialCardView;

import pe.edu.appempleoslocal.R;

public class SeleccionRolActivity extends AppCompatActivity {

    private MaterialCardView cardPostulante;
    private MaterialCardView cardEmpresa;
    private RadioButton rbPostulante;
    private RadioButton rbEmpresa;
    private Button btnContinuar;

    private String rolSeleccionado = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seleccion_rol);

        // Binding de Vistas
        cardPostulante = findViewById(R.id.cardPostulante);
        cardEmpresa = findViewById(R.id.cardEmpresa);
        rbPostulante = findViewById(R.id.rbPostulante);
        rbEmpresa = findViewById(R.id.rbEmpresa);
        btnContinuar = findViewById(R.id.btnContinuar);

        // Configuración de Listeners
        setupListeners();
    }

    private void setupListeners() {
        cardPostulante.setOnClickListener(v -> seleccionarRol("postulante"));
        cardEmpresa.setOnClickListener(v -> seleccionarRol("empresa"));

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        btnContinuar.setOnClickListener(v -> {
            if (rolSeleccionado == null) {
                Toast.makeText(this, "Por favor, selecciona un rol", Toast.LENGTH_SHORT).show();
                return;
            }

            if ("postulante".equals(rolSeleccionado)) {
                // Navegar a la pantalla de registro de postulante
                Intent intent = new Intent(SeleccionRolActivity.this, RegistroPostulantePaso1Activity.class);
                startActivity(intent);
            } else if ("empresa".equals(rolSeleccionado)) {
                // Registro de empresa aún no implementado
                Toast.makeText(this, "Registro de Empresa aún no implementado.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void seleccionarRol(String rol) {
        rolSeleccionado = rol;

        int colorSeleccionado = ContextCompat.getColor(this, R.color.blue_500);
        int colorDeseleccionado = ContextCompat.getColor(this, R.color.gray_300);
        int colorFondoSeleccionado = ContextCompat.getColor(this, R.color.blue_50);
        int colorFondoDeseleccionado = ContextCompat.getColor(this, android.R.color.white);

        if ("postulante".equals(rol)) {
            cardPostulante.setStrokeColor(colorSeleccionado);
            cardPostulante.setCardBackgroundColor(colorFondoSeleccionado);
            rbPostulante.setChecked(true);

            cardEmpresa.setStrokeColor(colorDeseleccionado);
            cardEmpresa.setCardBackgroundColor(colorFondoDeseleccionado);
            rbEmpresa.setChecked(false);
        } else {
            cardPostulante.setStrokeColor(colorDeseleccionado);
            cardPostulante.setCardBackgroundColor(colorFondoDeseleccionado);
            rbPostulante.setChecked(false);

            cardEmpresa.setStrokeColor(colorSeleccionado);
            cardEmpresa.setCardBackgroundColor(colorFondoDeseleccionado);
            rbEmpresa.setChecked(true);
        }

        btnContinuar.setEnabled(true);
    }
}
