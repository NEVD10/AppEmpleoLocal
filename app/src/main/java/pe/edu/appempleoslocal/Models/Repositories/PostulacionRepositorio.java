package pe.edu.appempleoslocal.Models.Repositories;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;

import pe.edu.appempleoslocal.Utils.AppExecutors;
import pe.edu.appempleoslocal.Utils.Result;

public class PostulacionRepositorio {

    private static PostulacionRepositorio instancia;
    private final AppExecutors appExecutors;

    private PostulacionRepositorio() {
        this.appExecutors = AppExecutors.obtenerInstancia();
    }

    public static synchronized PostulacionRepositorio obtenerInstancia() {
        if (instancia == null) {
            instancia = new PostulacionRepositorio();
        }
        return instancia;
    }

    public static class PostulacionResumen {
        public String tituloOferta;
        public String nombreEmpresa;
        public String estado;
        public String idOferta;

        public PostulacionResumen(String tituloOferta, String nombreEmpresa, String estado, String idOferta) {
            this.tituloOferta = tituloOferta;
            this.nombreEmpresa = nombreEmpresa;
            this.estado = estado;
            this.idOferta = idOferta;
        }
    }

    public LiveData<Result<List<PostulacionResumen>>> obtenerPostulacionesRecientes(String postulanteId, int limite) {
        MutableLiveData<Result<List<PostulacionResumen>>> liveData = new MutableLiveData<>();
        liveData.setValue(Result.loading());

        appExecutors.ejecutarEnNetworkIO(() -> {
            try {
                Thread.sleep(1000);
                List<PostulacionResumen> lista = new ArrayList<>();
                lista.add(new PostulacionResumen("Diseñador UX/UI", "Creativa Studios", "ENVIADA", "1"));
                lista.add(new PostulacionResumen("Project Manager", "Global Systems", "VISTO", "2"));
                lista.add(new PostulacionResumen("Frontend Developer", "App Innovate", "ENTREVISTA", "3"));
                lista.add(new PostulacionResumen("QA Tester", "Quality First S.A.", "FINALIZADA", "4"));
                
                appExecutors.ejecutarEnMainThread(() -> {
                    liveData.setValue(Result.success(lista));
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
