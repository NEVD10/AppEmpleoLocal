package pe.edu.appempleoslocal.Models.Repositories;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import pe.edu.appempleoslocal.Network.ApiClient;
import pe.edu.appempleoslocal.Network.ApiService;
import pe.edu.appempleoslocal.Utils.AppExecutors;
import pe.edu.appempleoslocal.Utils.Result;

public class PostulanteRepositorio {

    private static PostulanteRepositorio instancia;
    private final ApiService apiService;
    private final AppExecutors appExecutors;

    private PostulanteRepositorio() {
        this.apiService = ApiClient.getApiService();
        this.appExecutors = AppExecutors.obtenerInstancia();
    }

    public static synchronized PostulanteRepositorio obtenerInstancia() {
        if (instancia == null) {
            instancia = new PostulanteRepositorio();
        }
        return instancia;
    }

    public static class ResumenPostulante {
        public int vistas;
        public int entrevistas;
        public int guardadas;

        public ResumenPostulante(int vistas, int entrevistas, int guardadas) {
            this.vistas = vistas;
            this.entrevistas = entrevistas;
            this.guardadas = guardadas;
        }
    }

    public LiveData<Result<ResumenPostulante>> obtenerResumen(String postulanteId) {
        MutableLiveData<Result<ResumenPostulante>> liveData = new MutableLiveData<>();
        liveData.setValue(Result.loading());

        // Simulando llamada a API
        appExecutors.ejecutarEnNetworkIO(() -> {
            try {
                Thread.sleep(1000);
                appExecutors.ejecutarEnMainThread(() -> {
                    liveData.setValue(Result.success(new ResumenPostulante(45, 3, 8)));
                });
            } catch (InterruptedException e) {
                appExecutors.ejecutarEnMainThread(() -> {
                    liveData.setValue(Result.error(e));
                });
            }
        });

        return liveData;
    }
}
