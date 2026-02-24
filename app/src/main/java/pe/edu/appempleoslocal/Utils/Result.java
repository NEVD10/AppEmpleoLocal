package pe.edu.appempleoslocal.Utils;

/**
 * Clase genérica que encapsula el resultado de una operación.
 * Puede ser un éxito con datos o un error.
 *
 * @param <T> Tipo de datos en caso de éxito
 */
public class Result<T> {

    public static final int STATUS_LOADING = 0;
    public static final int STATUS_SUCCESS = 1;
    public static final int STATUS_ERROR = 2;

    private final int status;
    private final T data;
    private final String mensaje;
    private final Throwable throwable;

    // ==================== CONSTRUCTORES ====================

    /**
     * Constructor privado.
     */
    private Result(int status, T data, String mensaje, Throwable throwable) {
        this.status = status;
        this.data = data;
        this.mensaje = mensaje;
        this.throwable = throwable;
    }

    // ==================== MÉTODOS ESTÁTICOS ====================

    /**
     * Crea un resultado exitoso con datos.
     *
     * @param data Datos devueltos
     * @param <T>  Tipo genérico
     * @return Result con estado SUCCESS
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(STATUS_SUCCESS, data, null, null);
    }

    /**
     * Crea un resultado de error con mensaje.
     *
     * @param mensaje Mensaje de error
     * @param <T>     Tipo genérico
     * @return Result con estado ERROR
     */
    public static <T> Result<T> error(String mensaje) {
        return new Result<>(STATUS_ERROR, null, mensaje, null);
    }

    /**
     * Crea un resultado de error con excepción.
     *
     * @param throwable Excepción
     * @param <T>       Tipo genérico
     * @return Result con estado ERROR
     */
    public static <T> Result<T> error(Throwable throwable) {
        return new Result<>(STATUS_ERROR, null, throwable.getMessage(), throwable);
    }

    /**
     * Crea un resultado de error con mensaje y excepción.
     *
     * @param mensaje   Mensaje de error
     * @param throwable Excepción
     * @param <T>       Tipo genérico
     * @return Result con estado ERROR
     */
    public static <T> Result<T> error(String mensaje, Throwable throwable) {
        return new Result<>(STATUS_ERROR, null, mensaje, throwable);
    }

    /**
     * Crea un resultado en estado de carga.
     *
     * @param <T> Tipo genérico
     * @return Result con estado LOADING
     */
    public static <T> Result<T> loading() {
        return new Result<>(STATUS_LOADING, null, null, null);
    }

    // ==================== GETTERS ====================

    public int getStatus() {
        return status;
    }

    public T getData() {
        return data;
    }

    public String getMensaje() {
        return mensaje;
    }

    public Throwable getThrowable() {
        return throwable;
    }

    // ==================== MÉTODOS DE VALIDACIÓN ====================

    /**
     * Verifica si el resultado es exitoso.
     *
     * @return true si status es SUCCESS
     */
    public boolean isSuccess() {
        return status == STATUS_SUCCESS;
    }

    /**
     * Verifica si el resultado es un error.
     *
     * @return true si status es ERROR
     */
    public boolean isError() {
        return status == STATUS_ERROR;
    }

    /**
     * Verifica si está en estado de carga.
     *
     * @return true si status es LOADING
     */
    public boolean isLoading() {
        return status == STATUS_LOADING;
    }

    // ==================== MÉTODOS ====================

    @Override
    public String toString() {
        return "Result{" +
                "status=" + statusToString() +
                ", data=" + data +
                ", mensaje='" + mensaje + '\'' +
                ", throwable=" + (throwable != null ? throwable.getClass().getSimpleName() : "null") +
                '}';
    }

    private String statusToString() {
        switch (status) {
            case STATUS_LOADING:
                return "LOADING";
            case STATUS_SUCCESS:
                return "SUCCESS";
            case STATUS_ERROR:
                return "ERROR";
            default:
                return "UNKNOWN";
        }
    }
}

