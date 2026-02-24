package pe.edu.appempleoslocal.Models.Database.Daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import pe.edu.appempleoslocal.Models.Database.OfertaGuardadaEntidad;

import java.util.List;

/**
 * DAO (Data Access Object) para operaciones de OfertaGuardada en la BD local.
 * Define las operaciones CRUD para la tabla 'ofertaguardada'.
 */
@Dao
public interface OfertaGuardadaDao {

    // ==================== INSERT ====================

    /**
     * Inserta una nueva oferta guardada.
     *
     * @param ofertaGuardada Oferta a insertar
     * @return ID de la fila insertada
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(OfertaGuardadaEntidad ofertaGuardada);

    /**
     * Inserta múltiples ofertas guardadas.
     *
     * @param ofertas Lista de ofertas
     * @return Array de IDs insertados
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long[] insertAll(List<OfertaGuardadaEntidad> ofertas);

    // ==================== UPDATE ====================

    /**
     * Actualiza una oferta guardada.
     *
     * @param ofertaGuardada Oferta a actualizar
     * @return Cantidad de filas actualizadas
     */
    @Update
    int update(OfertaGuardadaEntidad ofertaGuardada);

    /**
     * Actualiza el estado de sincronización de una oferta.
     *
     * @param id ID de la oferta
     * @param sincronizado Estado de sincronización
     * @return Cantidad de filas actualizadas
     */
    @Query("UPDATE ofertaguardada SET sincronizado = :sincronizado WHERE id = :id")
    int updateSincronizado(String id, Boolean sincronizado);

    // ==================== DELETE ====================

    /**
     * Elimina una oferta guardada.
     *
     * @param ofertaGuardada Oferta a eliminar
     * @return Cantidad de filas eliminadas
     */
    @Delete
    int delete(OfertaGuardadaEntidad ofertaGuardada);

    /**
     * Elimina una oferta guardada por ID.
     *
     * @param id ID de la oferta a eliminar
     * @return Cantidad de filas eliminadas
     */
    @Query("DELETE FROM ofertaguardada WHERE id = :id")
    int deleteById(String id);

    /**
     * Elimina todas las ofertas guardadas de un postulante.
     *
     * @param postulanteId ID del postulante
     * @return Cantidad de filas eliminadas
     */
    @Query("DELETE FROM ofertaguardada WHERE postulanteId = :postulanteId")
    int deleteByPostulante(String postulanteId);

    /**
     * Elimina todas las ofertas guardadas.
     *
     * @return Cantidad de filas eliminadas
     */
    @Query("DELETE FROM ofertaguardada")
    int deleteAll();

    // ==================== SELECT ====================

    /**
     * Obtiene una oferta guardada por ID.
     *
     * @param id ID de la oferta
     * @return Oferta guardada o null
     */
    @Query("SELECT * FROM ofertaguardada WHERE id = :id")
    OfertaGuardadaEntidad getById(String id);

    /**
     * Obtiene todas las ofertas guardadas de un postulante.
     *
     * @param postulanteId ID del postulante
     * @return LiveData con lista de ofertas guardadas
     */
    @Query("SELECT * FROM ofertaguardada WHERE postulanteId = :postulanteId ORDER BY fechaGuardado DESC")
    LiveData<List<OfertaGuardadaEntidad>> getByPostulanteLiveData(String postulanteId);

    /**
     * Obtiene todas las ofertas guardadas de un postulante (sincrónico).
     *
     * @param postulanteId ID del postulante
     * @return Lista de ofertas guardadas
     */
    @Query("SELECT * FROM ofertaguardada WHERE postulanteId = :postulanteId ORDER BY fechaGuardado DESC")
    List<OfertaGuardadaEntidad> getByPostulante(String postulanteId);

    /**
     * Obtiene una oferta guardada específica del postulante.
     *
     * @param postulanteId ID del postulante
     * @param ofertaId ID de la oferta
     * @return Oferta guardada o null
     */
    @Query("SELECT * FROM ofertaguardada WHERE postulanteId = :postulanteId AND ofertaId = :ofertaId")
    OfertaGuardadaEntidad getByPostulanteAndOferta(String postulanteId, String ofertaId);

    /**
     * Obtiene todas las ofertas guardadas sin sincronizar.
     *
     * @return LiveData con lista de ofertas no sincronizadas
     */
    @Query("SELECT * FROM ofertaguardada WHERE sincronizado = 0 ORDER BY fechaGuardado ASC")
    LiveData<List<OfertaGuardadaEntidad>> getNoSincronizadasLiveData();

    /**
     * Obtiene todas las ofertas guardadas sin sincronizar (sincrónico).
     *
     * @return Lista de ofertas no sincronizadas
     */
    @Query("SELECT * FROM ofertaguardada WHERE sincronizado = 0 ORDER BY fechaGuardado ASC")
    List<OfertaGuardadaEntidad> getNoSincronizadas();

    /**
     * Obtiene todas las ofertas guardadas.
     *
     * @return LiveData con lista de todas las ofertas
     */
    @Query("SELECT * FROM ofertaguardada ORDER BY fechaGuardado DESC")
    LiveData<List<OfertaGuardadaEntidad>> getAllLiveData();

    /**
     * Obtiene todas las ofertas guardadas (sincrónico).
     *
     * @return Lista de todas las ofertas
     */
    @Query("SELECT * FROM ofertaguardada ORDER BY fechaGuardado DESC")
    List<OfertaGuardadaEntidad> getAll();

    /**
     * Obtiene la cantidad de ofertas guardadas de un postulante.
     *
     * @param postulanteId ID del postulante
     * @return Cantidad de ofertas
     */
    @Query("SELECT COUNT(*) FROM ofertaguardada WHERE postulanteId = :postulanteId")
    int countByPostulante(String postulanteId);

    /**
     * Obtiene la cantidad total de ofertas guardadas.
     *
     * @return Cantidad total
     */
    @Query("SELECT COUNT(*) FROM ofertaguardada")
    int getTotal();

    /**
     * Verifica si una oferta está guardada.
     *
     * @param postulanteId ID del postulante
     * @param ofertaId ID de la oferta
     * @return true si existe, false en caso contrario
     */
    @Query("SELECT COUNT(*) > 0 FROM ofertaguardada WHERE postulanteId = :postulanteId AND ofertaId = :ofertaId")
    boolean exists(String postulanteId, String ofertaId);
}

