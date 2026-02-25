package pe.edu.appempleoslocal.Controllers.Auth;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

import pe.edu.appempleoslocal.Controllers.Postulante.Adapters.HabilidadBusquedaAdapter;
import pe.edu.appempleoslocal.Controllers.Postulante.DashboardPostulanteActivity;
import pe.edu.appempleoslocal.Models.Entities.Habilidad;
import pe.edu.appempleoslocal.Models.Entities.Usuario;
import pe.edu.appempleoslocal.Models.Repositories.AuthRepositorio;
import pe.edu.appempleoslocal.Models.Repositories.HabilidadRepositorio;
import pe.edu.appempleoslocal.Network.Dto.RegistroPostulanteRequest;
import pe.edu.appempleoslocal.R;
import pe.edu.appempleoslocal.Utils.SesionManager;

public class RegistroPostulantePaso3Activity extends AppCompatActivity {

    private TextInputEditText etBuscarHabilidades;
    private RecyclerView rvResultados;
    private ChipGroup chipGroupHabilidades;
    private Button btnElegirPDF, btnCompletarRegistro;
    private TextView tvNombreArchivo, tvVolverPaso2;
    private ProgressBar progressBar;

    private HabilidadBusquedaAdapter adapterResultados;
    private List<Habilidad> todasLasHabilidades = new ArrayList<>();
    private List<Habilidad> seleccionadas = new ArrayList<>();

    private Uri pdfUri;
    private RegistroPostulanteRequest registroRequest;

    private final ActivityResultLauncher<String> selectPdfLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(), this::manejarPdfSeleccionado);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_postulante_paso3);

        registroRequest = new RegistroPostulanteRequest();
        
        recuperarDatosPrevios();
        initViews();
        setupSearch();
        loadHabilidades();
        setupListeners();
    }

    private void recuperarDatosPrevios() {
        Intent i = getIntent();
        if (i != null) {
            registroRequest.setNombre(i.getStringExtra("nombre"));
            registroRequest.setApellido(i.getStringExtra("apellido"));
            registroRequest.setEmail(i.getStringExtra("email"));
            registroRequest.setPassword(i.getStringExtra("password"));
            registroRequest.setTipoDocumento(i.getStringExtra("tipoDocumento"));
            registroRequest.setNumeroDocumento(i.getStringExtra("numeroDocumento"));
            registroRequest.setFechaNacimiento(i.getStringExtra("fechaNacimiento"));
            registroRequest.setTelefono(i.getStringExtra("telefono"));
            registroRequest.setDepartamento(i.getStringExtra("departamento"));
            registroRequest.setProvincia(i.getStringExtra("provincia"));
            registroRequest.setDistrito(i.getStringExtra("distrito"));
            registroRequest.setLatitud(i.getDoubleExtra("latitud", 0.0));
            registroRequest.setLongitud(i.getDoubleExtra("longitud", 0.0));
        }
    }

    private void initViews() {
        etBuscarHabilidades = findViewById(R.id.etBuscarHabilidades);
        rvResultados = findViewById(R.id.rvResultadosHabilidades);
        chipGroupHabilidades = findViewById(R.id.chipGroupHabilidades);
        btnElegirPDF = findViewById(R.id.btnElegirPDF);
        btnCompletarRegistro = findViewById(R.id.btnCompletarRegistro);
        tvNombreArchivo = findViewById(R.id.tvNombreArchivo);
        tvVolverPaso2 = findViewById(R.id.tvVolverPaso2);
        progressBar = findViewById(R.id.progressBar);

        rvResultados.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setupSearch() {
        adapterResultados = new HabilidadBusquedaAdapter(new ArrayList<>(), this::agregarHabilidad);
        rvResultados.setAdapter(adapterResultados);

        etBuscarHabilidades.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrarHabilidades(s.toString());
            }
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadHabilidades() {
        HabilidadRepositorio.obtenerInstancia().obtenerHabilidades().observe(this, result -> {
            if (result.isSuccess()) {
                todasLasHabilidades = result.getData();
            }
        });
    }

    private void filtrarHabilidades(String query) {
        if (query.isEmpty()) {
            findViewById(R.id.cardResultados).setVisibility(View.GONE);
            return;
        }
        List<Habilidad> filtradas = new ArrayList<>();
        for (Habilidad h : todasLasHabilidades) {
            if (h.getNombre().toLowerCase().contains(query.toLowerCase()) && !seleccionadas.contains(h)) {
                filtradas.add(h);
            }
        }
        adapterResultados.setHabilidades(filtradas);
        findViewById(R.id.cardResultados).setVisibility(filtradas.isEmpty() ? View.GONE : View.VISIBLE);
    }

    private void agregarHabilidad(Habilidad habilidad) {
        seleccionadas.add(habilidad);
        Chip chip = new Chip(this);
        chip.setText(habilidad.getNombre());
        chip.setCloseIconVisible(true);
        chip.setOnCloseIconClickListener(v -> {
            chipGroupHabilidades.removeView(chip);
            seleccionadas.remove(habilidad);
        });
        chipGroupHabilidades.addView(chip);
        etBuscarHabilidades.setText("");
        findViewById(R.id.cardResultados).setVisibility(View.GONE);
    }

    private void manejarPdfSeleccionado(Uri uri) {
        if (uri == null) return;
        pdfUri = uri;
        Cursor cursor = getContentResolver().query(uri, null, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            int nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
            int sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE);
            String nombre = cursor.getString(nameIndex);
            long size = cursor.getLong(sizeIndex);
            if (size > 5 * 1024 * 1024) {
                Toast.makeText(this, "El archivo supera los 5MB", Toast.LENGTH_SHORT).show();
                pdfUri = null;
                tvNombreArchivo.setText("PDF MÁX. 5MB");
            } else {
                tvNombreArchivo.setText(nombre);
            }
            cursor.close();
        }
    }

    private void setupListeners() {
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        btnElegirPDF.setOnClickListener(v -> selectPdfLauncher.launch("application/pdf"));
        tvVolverPaso2.setOnClickListener(v -> finish());
        btnCompletarRegistro.setOnClickListener(v -> enviarRegistro());
    }

    private void enviarRegistro() {
        if (seleccionadas.isEmpty()) {
            Toast.makeText(this, "Selecciona al menos una habilidad", Toast.LENGTH_SHORT).show();
            return;
        }

        Integer[] ids = new Integer[seleccionadas.size()];
        for (int i = 0; i < seleccionadas.size(); i++) {
            ids[i] = seleccionadas.get(i).getId();
        }
        registroRequest.setHabilidadesIds(ids);

        AuthRepositorio.obtenerInstancia().registroPostulante(this, registroRequest, pdfUri).observe(this, res -> {
            if (res == null) return;

            if (res.isLoading()) {
                mostrarCargando(true);
            } else if (res.isSuccess() && res.getData() != null) {
                mostrarCargando(false);
                
                // Extraer datos de la nueva estructura de LoginResponse
                Usuario usuario = null;
                String token = res.getData().getToken();
                String rol = null;

                if (res.getData().getUsuarioData() != null) {
                    usuario = res.getData().getUsuarioData().getUsuarioBase();
                    if (usuario != null) rol = usuario.getRol();
                }

                SesionManager.establecerSesion(usuario, token, rol);
                
                Toast.makeText(this, "¡Registro completado con éxito!", Toast.LENGTH_LONG).show();
                irAlDashboard();
            } else if (res.isError()) {
                mostrarCargando(false);
                String errorMsg = res.getMensaje() != null ? res.getMensaje() : "Error desconocido";
                Toast.makeText(this, "Error: " + errorMsg, Toast.LENGTH_LONG).show();
                btnCompletarRegistro.setEnabled(true);
            }
        });
    }

    private void mostrarCargando(boolean cargando) {
        progressBar.setVisibility(cargando ? View.VISIBLE : View.GONE);
        btnCompletarRegistro.setEnabled(!cargando);
    }

    private void irAlDashboard() {
        Intent intent = new Intent(this, DashboardPostulanteActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
