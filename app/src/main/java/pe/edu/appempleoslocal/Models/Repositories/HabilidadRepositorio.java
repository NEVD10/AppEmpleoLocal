package pe.edu.appempleoslocal.Models.Repositories;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;

import pe.edu.appempleoslocal.Models.Entities.Habilidad;
import pe.edu.appempleoslocal.Network.ApiClient;
import pe.edu.appempleoslocal.Network.ApiService;
import pe.edu.appempleoslocal.Utils.AppExecutors;
import pe.edu.appempleoslocal.Utils.Result;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Repositorio para gestionar las habilidades.
 */
public class HabilidadRepositorio {

    private static HabilidadRepositorio instancia;
    private final ApiService apiService;
    private final AppExecutors appExecutors;

    private HabilidadRepositorio() {
        this.apiService = ApiClient.getApiService();
        this.appExecutors = AppExecutors.obtenerInstancia();
    }

    public static synchronized HabilidadRepositorio obtenerInstancia() {
        if (instancia == null) {
            instancia = new HabilidadRepositorio();
        }
        return instancia;
    }

    /**
     * Obtiene la lista de habilidades desde la API.
     * Si falla, devuelve una lista estática de ejemplo para no romper el flujo.
     */
    public LiveData<Result<List<Habilidad>>> obtenerHabilidades() {
        MutableLiveData<Result<List<Habilidad>>> liveData = new MutableLiveData<>();
        liveData.setValue(Result.loading());

        appExecutors.ejecutarEnNetworkIO(() -> {
            apiService.getHabilidades().enqueue(new Callback<List<Habilidad>>() {
                @Override
                public void onResponse(Call<List<Habilidad>> call, Response<List<Habilidad>> response) {
                    appExecutors.ejecutarEnMainThread(() -> {
                        if (response.isSuccessful() && response.body() != null) {
                            liveData.setValue(Result.success(response.body()));
                        } else {
                            liveData.setValue(Result.success(obtenerHabilidadesEjemplo()));
                        }
                    });
                }

                @Override
                public void onFailure(Call<List<Habilidad>> call, Throwable t) {
                    appExecutors.ejecutarEnMainThread(() -> {
                        liveData.setValue(Result.success(obtenerHabilidadesEjemplo()));
                    });
                }
            });
        });

        return liveData;
    }

    private List<Habilidad> obtenerHabilidadesEjemplo() {
        List<Habilidad> lista = new ArrayList<>();
        lista.add(new Habilidad(1, "Python", "HARD"));
        lista.add(new Habilidad(2, "SQL", "HARD"));
        lista.add(new Habilidad(3, "Trabajo en equipo", "SOFT"));
        lista.add(new Habilidad(4, "Comunicación", "SOFT"));
        lista.add(new Habilidad(5, "Liderazgo", "SOFT"));
        lista.add(new Habilidad(6, "Java", "HARD"));
        lista.add(new Habilidad(7, "Diseño UI/UX", "HARD"));
        lista.add(new Habilidad(8, "Gestión de proyectos", "SOFT"));
        return lista;
    }
}
