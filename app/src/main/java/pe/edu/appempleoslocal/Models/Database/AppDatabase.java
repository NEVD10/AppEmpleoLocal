package pe.edu.appempleoslocal.Models.Database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import pe.edu.appempleoslocal.Models.Database.Daos.OfertaGuardadaDao;

/**
 * Clase abstracta que representa la base de datos local (Room).
 * Define las entidades y proporciona acceso a los DAOs.
 */
@Database(
        entities = {OfertaGuardadaEntidad.class},
        version = 1,
        exportSchema = false
)
@TypeConverters({DateConverter.class})
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instancia = null;
    private static final Object LOCK = new Object();
    private static final String DB_NAME = "empleolocal_db";

    // ==================== MÉTODOS ABSTRACTOS (DAOs) ====================

    /**
     * Obtiene el DAO para operaciones de OfertaGuardada.
     *
     * @return OfertaGuardadaDao
     */
    public abstract OfertaGuardadaDao ofertaGuardadaDao();

    // ==================== SINGLETON ====================

    /**
     * Obtiene la instancia singleton de la base de datos.
     * Implementa double-checked locking para thread-safety.
     *
     * @param context Contexto de la aplicación
     * @return Instancia de AppDatabase
     */
    public static AppDatabase obtenerInstancia(Context context) {
        if (instancia == null) {
            synchronized (LOCK) {
                if (instancia == null) {
                    instancia = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            DB_NAME
                    )
                            // Permite ejecutar queries en el hilo principal (solo para desarrollo)
                            // .allowMainThreadQueries()
                            // Fallback a versiones antiguas sin migración explícita
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return instancia;
    }

    /**
     * Reinicia la instancia de la base de datos (útil para pruebas).
     */
    public static void resetInstance() {
        synchronized (LOCK) {
            if (instancia != null) {
                instancia.close();
            }
            instancia = null;
        }
    }

    /**
     * Cierra la conexión a la base de datos.
     */
    @Override
    public void close() {
        super.close();
        synchronized (LOCK) {
            instancia = null;
        }
    }

    @Override
    public String toString() {
        return "AppDatabase{" +
                "nombre=" + DB_NAME +
                ", versión=1" +
                '}';
    }
}

