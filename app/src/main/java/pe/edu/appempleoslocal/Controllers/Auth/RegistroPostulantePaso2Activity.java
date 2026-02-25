package pe.edu.appempleoslocal.Controllers.Auth;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Calendar;

import pe.edu.appempleoslocal.R;

public class RegistroPostulantePaso2Activity extends AppCompatActivity {

    private TextInputLayout tilNumeroDoc, tilFechaNac, tilTelefono;
    private TextInputEditText etNumeroDoc, etFechaNac, etTelefono;
    private Spinner spinnerTipoDoc, spinnerDepto, spinnerProvincia, spinnerDistrito;
    private Button btnAnterior, btnSiguiente;

    // Datos del paso anterior
    private String nombre, apellido, email, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_postulante_paso2);

        // Recibir datos del Paso 1
        Intent intentAnterior = getIntent();
        if (intentAnterior != null) {
            nombre = intentAnterior.getStringExtra("nombre");
            apellido = intentAnterior.getStringExtra("apellido");
            email = intentAnterior.getStringExtra("email");
            password = intentAnterior.getStringExtra("password");
        }

        initViews();
        setupSpinners();
        setupListeners();
    }

    private void initViews() {
        tilNumeroDoc = findViewById(R.id.tilNumeroDoc);
        tilFechaNac = findViewById(R.id.tilFechaNac);
        tilTelefono = findViewById(R.id.tilTelefono);

        etNumeroDoc = findViewById(R.id.etNumeroDoc);
        etFechaNac = findViewById(R.id.etFechaNac);
        etTelefono = findViewById(R.id.etTelefono);

        spinnerTipoDoc = findViewById(R.id.spinnerTipoDoc);
        spinnerDepto = findViewById(R.id.spinnerDepto);
        spinnerProvincia = findViewById(R.id.spinnerProvincia);
        spinnerDistrito = findViewById(R.id.spinnerDistrito);

        btnAnterior = findViewById(R.id.btnAnterior);
        btnSiguiente = findViewById(R.id.btnSiguiente);
    }

    private void setupSpinners() {
        // Tipo Documento
        ArrayAdapter<CharSequence> adapterTipoDoc = ArrayAdapter.createFromResource(this,
                R.array.tipos_documento, android.R.layout.simple_spinner_item);
        adapterTipoDoc.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTipoDoc.setAdapter(adapterTipoDoc);

        // Departamentos
        ArrayAdapter<CharSequence> adapterDepto = ArrayAdapter.createFromResource(this,
                R.array.departamentos, android.R.layout.simple_spinner_item);
        adapterDepto.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDepto.setAdapter(adapterDepto);

        spinnerDepto.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String depto = parent.getItemAtPosition(position).toString();
                if ("Lima".equals(depto)) {
                    cargarProvincias(R.array.provincias_lima);
                } else {
                    cargarProvincias(0);
                }
                validarFormulario();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        spinnerProvincia.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String provincia = parent.getItemAtPosition(position).toString();
                if ("Lima".equals(provincia)) {
                    cargarDistritos(R.array.distritos_lima_lima);
                } else {
                    cargarDistritos(0);
                }
                validarFormulario();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        spinnerDistrito.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                validarFormulario();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        
        spinnerTipoDoc.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                validarFormulario();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void cargarProvincias(int arrayResId) {
        if (arrayResId != 0) {
            ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                    arrayResId, android.R.layout.simple_spinner_item);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerProvincia.setAdapter(adapter);
            spinnerProvincia.setEnabled(true);
        } else {
            spinnerProvincia.setAdapter(null);
            spinnerProvincia.setEnabled(false);
            cargarDistritos(0);
        }
    }

    private void cargarDistritos(int arrayResId) {
        if (arrayResId != 0) {
            ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                    arrayResId, android.R.layout.simple_spinner_item);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerDistrito.setAdapter(adapter);
            spinnerDistrito.setEnabled(true);
        } else {
            spinnerDistrito.setAdapter(null);
            spinnerDistrito.setEnabled(false);
        }
    }

    private void setupListeners() {
        btnAnterior.setOnClickListener(v -> finish());
        
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        etFechaNac.setOnClickListener(v -> mostrarDatePicker());

        findViewById(R.id.btnSeleccionarUbicacion).setOnClickListener(v -> {
            Toast.makeText(this, "Funcionalidad de mapa próximamente", Toast.LENGTH_SHORT).show();
        });

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                validarFormulario();
            }
        };

        etNumeroDoc.addTextChangedListener(watcher);
        etFechaNac.addTextChangedListener(watcher);
        etTelefono.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                if (!s.toString().startsWith("+51 ")) {
                    etTelefono.setText("+51 ");
                    etTelefono.setSelection(etTelefono.getText().length());
                }
                validarFormulario();
            }
        });

        btnSiguiente.setOnClickListener(v -> {
            Intent intent = new Intent(this, RegistroPostulantePaso3Activity.class);
            // Datos Paso 1
            intent.putExtra("nombre", nombre);
            intent.putExtra("apellido", apellido);
            intent.putExtra("email", email);
            intent.putExtra("password", password);
            // Datos Paso 2
            intent.putExtra("tipoDocumento", spinnerTipoDoc.getSelectedItem().toString());
            intent.putExtra("numeroDocumento", etNumeroDoc.getText().toString().trim());
            intent.putExtra("fechaNacimiento", etFechaNac.getText().toString().trim());
            intent.putExtra("telefono", etTelefono.getText().toString().trim());
            intent.putExtra("departamento", spinnerDepto.getSelectedItem().toString());
            intent.putExtra("provincia", spinnerProvincia.getSelectedItem().toString());
            intent.putExtra("distrito", spinnerDistrito.getSelectedItem().toString());
            // Coordenadas (opcionales, por ahora null)
            intent.putExtra("latitud", 0.0); 
            intent.putExtra("longitud", 0.0);
            
            startActivity(intent);
        });
    }

    private void mostrarDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR) - 18;
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> {
                    String fecha = year1 + "-" + String.format("%02d", (monthOfYear + 1)) + "-" + String.format("%02d", dayOfMonth);
                    etFechaNac.setText(fecha);
                }, year, month, day);
        datePickerDialog.show();
    }

    private void validarFormulario() {
        String numDoc = etNumeroDoc.getText().toString().trim();
        String fecha = etFechaNac.getText().toString().trim();
        String tel = etTelefono.getText().toString().trim();
        
        boolean tipoDocValido = spinnerTipoDoc.getSelectedItemPosition() > 0;
        boolean deptoValido = spinnerDepto.getSelectedItemPosition() > 0;
        boolean provinciaValido = spinnerProvincia.getSelectedItem() != null && spinnerProvincia.getSelectedItemPosition() > 0;
        boolean distritoValido = spinnerDistrito.getSelectedItem() != null && spinnerDistrito.getSelectedItemPosition() > 0;
        
        boolean numDocValido = false;
        if (tipoDocValido) {
            String tipo = spinnerTipoDoc.getSelectedItem().toString();
            if ("DNI".equals(tipo)) numDocValido = numDoc.length() == 8;
            else if ("RUC".equals(tipo)) numDocValido = numDoc.length() == 11;
            else if ("CE".equals(tipo)) numDocValido = numDoc.length() >= 8;
        }

        boolean telValido = tel.replace(" ", "").length() == 12;

        boolean esValido = tipoDocValido && numDocValido && !fecha.isEmpty() && telValido &&
                deptoValido && provinciaValido && distritoValido;

        btnSiguiente.setEnabled(esValido);
    }
}
