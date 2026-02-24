package pe.edu.appempleoslocal.Utils;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/**
 * Clase que proporciona ejecutores para manejar operaciones en diferentes hilos.
 * Singleton que gestiona:
 * - diskIO: para operaciones de base de datos
 * - networkIO: para llamadas de red
 * - mainThread: para actualizar UI en el hilo principal
 */
public class AppExecutors {

    private static AppExecutors instancia = null;
    private static final Object LOCK = new Object();

    private final Executor diskIO;
    private final Executor networkIO;
    private final Executor mainThread;

    /**
     * Obtiene la instancia singleton de AppExecutors.
     *
     * @return Instancia de AppExecutors
     */
    public static AppExecutors obtenerInstancia() {
        if (instancia == null) {
            synchronized (LOCK) {
                if (instancia == null) {
                    instancia = new AppExecutors();
                }
            }
        }
        return instancia;
    }

    /**
     * Constructor privado que inicializa los ejecutores.
     */
    private AppExecutors() {
        // Executor para operaciones de disco/BD (máximo 3 threads)
        this.diskIO = Executors.newFixedThreadPool(3);

        // Executor para operaciones de red (máximo 2 threads)
        this.networkIO = Executors.newFixedThreadPool(2);

        // Executor para el hilo principal (UI)
        this.mainThread = new MainThreadExecutor();
    }

    /**
     * Obtiene el executor para operaciones de disco/BD.
     *
     * @return Executor diskIO
     */
    public Executor getDiskIO() {
        return diskIO;
    }

    /**
     * Obtiene el executor para operaciones de red.
     *
     * @return Executor networkIO
     */
    public Executor getNetworkIO() {
        return networkIO;
    }

    /**
     * Obtiene el executor para el hilo principal.
     *
     * @return Executor mainThread
     */
    public Executor getMainThread() {
        return mainThread;
    }

    /**
     * Ejecuta una tarea en el hilo de disco/BD.
     *
     * @param runnable Tarea a ejecutar
     */
    public void ejecutarEnDiskIO(Runnable runnable) {
        diskIO.execute(runnable);
    }

    /**
     * Ejecuta una tarea en el hilo de red.
     *
     * @param runnable Tarea a ejecutar
     */
    public void ejecutarEnNetworkIO(Runnable runnable) {
        networkIO.execute(runnable);
    }

    /**
     * Ejecuta una tarea en el hilo principal.
     *
     * @param runnable Tarea a ejecutar
     */
    public void ejecutarEnMainThread(Runnable runnable) {
        mainThread.execute(runnable);
    }

    /**
     * Executor personalizado para el hilo principal de Android.
     */
    private static class MainThreadExecutor implements Executor {

        private final android.os.Handler mainThreadHandler = new android.os.Handler(
                android.os.Looper.getMainLooper()
        );

        @Override
        public void execute(Runnable runnable) {
            mainThreadHandler.post(runnable);
        }
    }
}

