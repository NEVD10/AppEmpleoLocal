package pe.edu.appempleoslocal.Models.Repositories;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import pe.edu.appempleoslocal.Models.Database.AppDatabase;
import pe.edu.appempleoslocal.Models.Database.Daos.OfertaGuardadaDao;
import pe.edu.appempleoslocal.Models.Database.OfertaGuardadaEntidad;
import pe.edu.appempleoslocal.Models.Entities.Oferta;
import pe.edu.appempleoslocal.Network.ApiClient;
import pe.edu.appempleoslocal.Network.ApiService;
import pe.edu.appempleoslocal.Utils.AppExecutors;
import pe.edu.appempleoslocal.Utils.Result;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/**
 * Repositorio para operaciones con ofertas laborales.
 * Maneja llamadas a la API y almacenamiento offline con Room.
 */
public class OfertaRepositorio {

    private static OfertaRepositorio instancia = null;
    private static final Object LOCK = new Object();

    private final ApiService apiService;
    private final AppExecutors appExecutors;
    private final OfertaGuardadaDao ofertaGuardadaDao;
    private final Gson gson;

    /**
     * Obtiene la instancia singleton de OfertaRepositorio.
     *
     * @param context Contexto de la aplicación
     * @return Instancia de OfertaRepositorio
     */
    public static OfertaRepositorio obtenerInstancia(Context context) {
        if (instancia == null) {
            synchronized (LOCK) {
                if (instancia == null) {
                    instancia = new OfertaRepositorio(context);
                }
            }
        }
        return instancia;
    }

    /**
     * Constructor privado.
     *
     * @param context Contexto de la aplicación
     */
    private OfertaRepositorio(Context context) {
        this.apiService = ApiClient.getApiService();
        this.appExecutors = AppExecutors.obtenerInstancia();
        this.ofertaGuardadaDao = AppDatabase.obtenerInstancia(context).ofertaGuardadaDao();
        this.gson = new Gson();
    }

    // ==================== MÉTODOS DE LECTURA ====================

    /**
     * Obtiene ofertas guardadas de un postulante.
     *
     * @param postulanteId ID del postulante
     * @return LiveData con lista de ofertas guardadas
     */
    public LiveData<List<OfertaGuardadaEntidad>> obtenerOfertasGuardadas(String postulanteId) {
        return ofertaGuardadaDao.getByPostulanteLiveData(postulanteId);
    }

    /**
     * Obtiene una oferta desserializada del JSON almacenado.
     *
     * @param postulanteId ID del postulante
     * @param ofertaId ID de la oferta
     * @return LiveData con Oferta deserializada o null
     */
    public LiveData<Oferta> obtenerOfertaGuardada(String postulanteId, String ofertaId) {
        MutableLiveData<Oferta> resultado = new MutableLiveData<>();

        appExecutors.ejecutarEnDiskIO(() -> {
            try {
                OfertaGuardadaEntidad entidad = ofertaGuardadaDao
                        .getByPostulanteAndOferta(postulanteId, ofertaId);

                if (entidad != null && entidad.getOfertaData() != null) {
                    Oferta oferta = gson.fromJson(entidad.getOfertaData(), Oferta.class);
                    appExecutors.ejecutarEnMainThread(() -> {
                        resultado.setValue(oferta);
                    });
                } else {
                    appExecutors.ejecutarEnMainThread(() -> {
                        resultado.setValue(null);
                    });
                }
            } catch (Exception e) {
                e.printStackTrace();
                appExecutors.ejecutarEnMainThread(() -> {
                    resultado.setValue(null);
                });
            }
        });

        return resultado;
    }

    /**
     * Verifica si una oferta está guardada.
     *
     * @param postulanteId ID del postulante
     * @param ofertaId ID de la oferta
     * @return LiveData con booleano
     */
    public LiveData<Boolean> estaGuardada(String postulanteId, String ofertaId) {
        MutableLiveData<Boolean> resultado = new MutableLiveData<>();

        appExecutors.ejecutarEnDiskIO(() -> {
            boolean existe = ofertaGuardadaDao.exists(postulanteId, ofertaId);
            appExecutors.ejecutarEnMainThread(() -> {
                resultado.setValue(existe);
            });
        });

        return resultado;
    }

    // ==================== MÉTODOS DE ESCRITURA ====================

    /**
     * Guarda una oferta para verla offline.
     *
     * @param postulanteId ID del postulante
     * @param oferta Oferta a guardar
     * @return LiveData con resultado
     */
    public LiveData<Result<Void>> guardarOferta(String postulanteId, Oferta oferta) {
        MutableLiveData<Result<Void>> liveData = new MutableLiveData<>();
        liveData.setValue(Result.loading());

        appExecutors.ejecutarEnDiskIO(() -> {
            try {
                String id = UUID.randomUUID().toString();
                String fechaGuardado = obtenerFechaActual();
                String ofertaJson = gson.toJson(oferta);

                OfertaGuardadaEntidad entidad = new OfertaGuardadaEntidad(
                        id,
                        postulanteId,
                        String.valueOf(oferta.getId()),
                        fechaGuardado,
                        ofertaJson
                );
                entidad.setSincronizado(true);

                ofertaGuardadaDao.insert(entidad);

                appExecutors.ejecutarEnMainThread(() -> {
                    liveData.setValue(Result.success(null));
                });
            } catch (Exception e) {
                appExecutors.ejecutarEnMainThread(() -> {
                    liveData.setValue(Result.error(e));
                });
            }
        });

        return liveData;
    }

    /**
     * Elimina una oferta guardada.
     *
     * @param postulanteId ID del postulante
     * @param ofertaId ID de la oferta
     * @return LiveData con resultado
     */
    public LiveData<Result<Void>> eliminarOfertaGuardada(String postulanteId, String ofertaId) {
        MutableLiveData<Result<Void>> liveData = new MutableLiveData<>();
        liveData.setValue(Result.loading());

        appExecutors.ejecutarEnDiskIO(() -> {
            try {
                OfertaGuardadaEntidad entidad = ofertaGuardadaDao
                        .getByPostulanteAndOferta(postulanteId, ofertaId);

                if (entidad != null) {
                    ofertaGuardadaDao.delete(entidad);
                    appExecutors.ejecutarEnMainThread(() -> {
                        liveData.setValue(Result.success(null));
                    });
                } else {
                    appExecutors.ejecutarEnMainThread(() -> {
                        liveData.setValue(Result.error("Oferta no encontrada"));
                    });
                }
            } catch (Exception e) {
                appExecutors.ejecutarEnMainThread(() -> {
                    liveData.setValue(Result.error(e));
                });
            }
        });

        return liveData;
    }

    /**
     * Obtiene el total de ofertas guardadas de un postulante.
     *
     * @param postulanteId ID del postulante
     * @return LiveData con la cantidad
     */
    public LiveData<Integer> contarOfertasGuardadas(String postulanteId) {
        MutableLiveData<Integer> resultado = new MutableLiveData<>();

        appExecutors.ejecutarEnDiskIO(() -> {
            int count = ofertaGuardadaDao.countByPostulante(postulanteId);
            appExecutors.ejecutarEnMainThread(() -> {
                resultado.setValue(count);
            });
        });

        return resultado;
    }

    // ==================== MÉTODOS AUXILIARES ====================

    /**
     * Obtiene la fecha actual en formato ISO 8601.
     *
     * @return String con fecha y hora actual
     */
    private String obtenerFechaActual() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date());
    }

    @Override
    public String toString() {
        return "OfertaRepositorio{" +
                "instancia de repositorio de ofertas" +
                '}';
    }
}

