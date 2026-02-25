package pe.edu.appempleoslocal.Controllers.Postulante;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

import pe.edu.appempleoslocal.Controllers.Auth.LoginActivity;
import pe.edu.appempleoslocal.Controllers.Postulante.Adapters.PostulacionRecienteAdapter;
import pe.edu.appempleoslocal.Models.Entities.Postulante;
import pe.edu.appempleoslocal.Models.Entities.Usuario;
import pe.edu.appempleoslocal.Models.Repositories.FeriaRepositorio;
import pe.edu.appempleoslocal.Models.Repositories.PostulacionRepositorio;
import pe.edu.appempleoslocal.Models.Repositories.PostulanteRepositorio;
import pe.edu.appempleoslocal.R;
import pe.edu.appempleoslocal.Utils.SesionManager;

public class DashboardPostulanteActivity extends AppCompatActivity {

    private TextView tvSaludo, tvVistas, tvEntrevistas, tvGuardadas;
    private TextView tvNombreEvento, tvFechaEvento, tvDistanciaEvento;
    private RecyclerView rvPostulaciones;
    private PostulacionRecienteAdapter adapter;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard_postulante);

        if (!SesionManager.haySesionActiva()) {
            irALogin();
            return;
        }

        initViews();
        setupRecyclerView();
        loadData();
        setupBottomNavigation();
    }

    private void initViews() {
        tvSaludo = findViewById(R.id.tvSaludo);
        
        // Métricas
        View cardVistas = findViewById(R.id.cardVistas);
        tvVistas = cardVistas.findViewById(R.id.tvMetricValue);
        ((TextView)cardVistas.findViewById(R.id.tvMetricLabel)).setText("Vistas");

        View cardEntrevistas = findViewById(R.id.cardEntrevistas);
        tvEntrevistas = cardEntrevistas.findViewById(R.id.tvMetricValue);
        ((TextView)cardEntrevistas.findViewById(R.id.tvMetricLabel)).setText("Entrevistas");

        View cardGuardadas = findViewById(R.id.cardGuardadas);
        tvGuardadas = cardGuardadas.findViewById(R.id.tvMetricValue);
        ((TextView)cardGuardadas.findViewById(R.id.tvMetricLabel)).setText("Guardadas");

        // Eventos
        tvNombreEvento = findViewById(R.id.tvNombreEvento);
        tvFechaEvento = findViewById(R.id.tvFechaEvento);
        tvDistanciaEvento = findViewById(R.id.tvDistanciaEvento);

        rvPostulaciones = findViewById(R.id.rvPostulacionesRecientes);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        findViewById(R.id.btnVerTodo).setOnClickListener(v -> {
            // Intent intent = new Intent(this, MisPostulacionesActivity.class);
            // startActivity(intent);
            Toast.makeText(this, "Navegando a Mis Postulaciones...", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnRegistrarmeEvento).setOnClickListener(v -> {
            Toast.makeText(this, "Registro a evento en desarrollo", Toast.LENGTH_SHORT).show();
        });
    }

    private void setupRecyclerView() {
        rvPostulaciones.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PostulacionRecienteAdapter(new ArrayList<>(), postulacion -> {
            Toast.makeText(this, "Detalle de: " + postulacion.tituloOferta, Toast.LENGTH_SHORT).show();
        });
        rvPostulaciones.setAdapter(adapter);
    }

    private void loadData() {
        Usuario usuario = SesionManager.obtenerUsuarioActual();
        if (usuario instanceof Postulante) {
            tvSaludo.setText("Hola, " + ((Postulante) usuario).getNombre());
        } else if (usuario != null) {
            tvSaludo.setText("Hola, " + usuario.getEmail());
        }

        String userId = String.valueOf(SesionManager.obtenerIdUsuario());

        // Cargar Resumen
        PostulanteRepositorio.obtenerInstancia().obtenerResumen(userId).observe(this, result -> {
            if (result.isSuccess() && result.getData() != null) {
                tvVistas.setText(String.valueOf(result.getData().vistas));
                tvEntrevistas.setText(String.valueOf(result.getData().entrevistas));
                tvGuardadas.setText(String.valueOf(result.getData().guardadas));
            }
        });

        // Cargar Postulaciones
        PostulacionRepositorio.obtenerInstancia().obtenerPostulacionesRecientes(userId, 4).observe(this, result -> {
            if (result.isSuccess() && result.getData() != null) {
                adapter = new PostulacionRecienteAdapter(result.getData(), postulacion -> {
                    Toast.makeText(this, "Click en " + postulacion.tituloOferta, Toast.LENGTH_SHORT).show();
                });
                rvPostulaciones.setAdapter(adapter);
            }
        });

        // Cargar Evento
        FeriaRepositorio.obtenerInstancia().obtenerProximoEvento(userId).observe(this, result -> {
            if (result.isSuccess() && result.getData() != null) {
                tvNombreEvento.setText(result.getData().getTitulo());
                tvFechaEvento.setText("24 Oct"); // Simulación de formato
                tvDistanciaEvento.setText("📍 A 3.8 km");
            }
        });
    }

    private void setupBottomNavigation() {
        bottomNavigation.setSelectedItemId(R.id.nav_inicio);
        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_inicio) return true;
            
            if (id == R.id.nav_empleos) {
                // startActivity(new Intent(this, MapaOfertasActivity.class));
                Toast.makeText(this, "Sección Empleos", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.nav_mensajes) {
                Toast.makeText(this, "Sección Mensajes", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.nav_perfil) {
                // startActivity(new Intent(this, PerfilPostulanteActivity.class));
                Toast.makeText(this, "Sección Perfil", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
    }

    private void irALogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
