package pe.edu.appempleoslocal.Models.Repositories;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import pe.edu.appempleoslocal.Models.Entities.FeriaLaboral;
import pe.edu.appempleoslocal.Utils.AppExecutors;
import pe.edu.appempleoslocal.Utils.Result;

public class FeriaRepositorio {

    private static FeriaRepositorio instancia;
    private final AppExecutors appExecutors;

    private FeriaRepositorio() {
        this.appExecutors = AppExecutors.obtenerInstancia();
    }

    public static synchronized FeriaRepositorio obtenerInstancia() {
        if (instancia == null) {
            instancia = new FeriaRepositorio();
        }
        return instancia;
    }

    public LiveData<Result<FeriaLaboral>> obtenerProximoEvento(String postulanteId) {
        MutableLiveData<Result<FeriaLaboral>> liveData = new MutableLiveData<>();
        liveData.setValue(Result.loading());

        appExecutors.ejecutarEnNetworkIO(() -> {
            try {
                Thread.sleep(1000);
                FeriaLaboral feria = new FeriaLaboral();
                feria.setId(1);
                feria.setTitulo("Feria Laboral Ciudad Norte");
                feria.setFecha("2024-10-24T09:00:00");
                feria.setLatitud(-12.046374);
                feria.setLongitud(-77.042793);
                
                appExecutors.ejecutarEnMainThread(() -> {
                    liveData.setValue(Result.success(feria));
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
