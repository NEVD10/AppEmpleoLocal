package pe.edu.appempleoslocal.Models.Repositories;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import pe.edu.appempleoslocal.Models.Entities.Empresa;
import pe.edu.appempleoslocal.Models.Entities.Postulante;
import pe.edu.appempleoslocal.Network.ApiClient;
import pe.edu.appempleoslocal.Network.ApiService;
import pe.edu.appempleoslocal.Network.Dto.LoginRequest;
import pe.edu.appempleoslocal.Network.Dto.LoginResponse;
import pe.edu.appempleoslocal.Network.Dto.RegistroEmpresaRequest;
import pe.edu.appempleoslocal.Network.Dto.RegistroPostulanteRequest;
import pe.edu.appempleoslocal.Network.Dto.RecuperarContrasenaRequest;
import pe.edu.appempleoslocal.Network.Dto.MensajeResponse;
import pe.edu.appempleoslocal.Utils.AppExecutors;
import pe.edu.appempleoslocal.Utils.Result;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Repositorio singleton para operaciones de autenticación.
 * Encapsula todas las llamadas a la API de autenticación.
 * Usa LiveData para exponer los resultados de forma reactiva.
 */
public class AuthRepositorio {

    private static AuthRepositorio instancia = null;
    private static final Object LOCK = new Object();

    private final ApiService apiService;
    private final AppExecutors appExecutors;

    // ==================== SINGLETON ====================

    /**
     * Obtiene la instancia singleton de AuthRepositorio.
     *
     * @return Instancia de AuthRepositorio
     */
    public static AuthRepositorio obtenerInstancia() {
        if (instancia == null) {
            synchronized (LOCK) {
                if (instancia == null) {
                    instancia = new AuthRepositorio();
                }
            }
        }
        return instancia;
    }

    /**
     * Constructor privado.
     */
    private AuthRepositorio() {
        this.apiService = ApiClient.getApiService();
        this.appExecutors = AppExecutors.obtenerInstancia();
    }

    // ==================== MÉTODOS DE AUTENTICACIÓN ====================

    /**
     * Realiza el login con email y contraseña.
     *
     * @param email    Email del usuario
     * @param password Contraseña
     * @return LiveData con el resultado de LoginResponse o error
     */
    public LiveData<Result<LoginResponse>> login(String email, String password) {
        MutableLiveData<Result<LoginResponse>> liveData = new MutableLiveData<>();

        // Mostrar estado de carga
        liveData.setValue(Result.loading());

        // Ejecutar en hilo de red
        appExecutors.ejecutarEnNetworkIO(() -> {
            try {
                LoginRequest request = new LoginRequest(email, password);
                Call<LoginResponse> call = apiService.login(request);

                call.enqueue(new Callback<LoginResponse>() {
                    @Override
                    public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                        appExecutors.ejecutarEnMainThread(() -> {
                            if (response.isSuccessful() && response.body() != null) {
                                liveData.setValue(Result.success(response.body()));
                            } else {
                                String mensajeError = obtenerMensajeError(response);
                                liveData.setValue(Result.error(mensajeError));
                            }
                        });
                    }

                    @Override
                    public void onFailure(Call<LoginResponse> call, Throwable t) {
                        appExecutors.ejecutarEnMainThread(() -> {
                            liveData.setValue(Result.error(t));
                        });
                    }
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
     * Registra un nuevo postulante.
     *
     * @param request DTO con los datos del postulante
     * @return LiveData con el resultado (Postulante creado) o error
     */
    public LiveData<Result<Postulante>> registroPostulante(RegistroPostulanteRequest request) {
        MutableLiveData<Result<Postulante>> liveData = new MutableLiveData<>();

        // Mostrar estado de carga
        liveData.setValue(Result.loading());

        // Ejecutar en hilo de red
        appExecutors.ejecutarEnNetworkIO(() -> {
            try {
                Call<pe.edu.appempleoslocal.Network.Dto.PostulanteResponse> call =
                    apiService.registroPostulante(request);

                call.enqueue(new Callback<pe.edu.appempleoslocal.Network.Dto.PostulanteResponse>() {
                    @Override
                    public void onResponse(Call<pe.edu.appempleoslocal.Network.Dto.PostulanteResponse> call,
                                         Response<pe.edu.appempleoslocal.Network.Dto.PostulanteResponse> response) {
                        appExecutors.ejecutarEnMainThread(() -> {
                            if (response.isSuccessful() && response.body() != null) {
                                // Convertir PostulanteResponse a Postulante
                                Postulante postulante = convertirResponseAPostulante(response.body());
                                liveData.setValue(Result.success(postulante));
                            } else {
                                String mensajeError = obtenerMensajeError(response);
                                liveData.setValue(Result.error(mensajeError));
                            }
                        });
                    }

                    @Override
                    public void onFailure(Call<pe.edu.appempleoslocal.Network.Dto.PostulanteResponse> call,
                                        Throwable t) {
                        appExecutors.ejecutarEnMainThread(() -> {
                            liveData.setValue(Result.error(t));
                        });
                    }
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
     * Registra una nueva empresa.
     *
     * @param request DTO con los datos de la empresa
     * @return LiveData con el resultado (Empresa creada) o error
     */
    public LiveData<Result<Empresa>> registroEmpresa(RegistroEmpresaRequest request) {
        MutableLiveData<Result<Empresa>> liveData = new MutableLiveData<>();

        // Mostrar estado de carga
        liveData.setValue(Result.loading());

        // Ejecutar en hilo de red
        appExecutors.ejecutarEnNetworkIO(() -> {
            try {
                Call<pe.edu.appempleoslocal.Network.Dto.EmpresaResponse> call =
                    apiService.registroEmpresa(request);

                call.enqueue(new Callback<pe.edu.appempleoslocal.Network.Dto.EmpresaResponse>() {
                    @Override
                    public void onResponse(Call<pe.edu.appempleoslocal.Network.Dto.EmpresaResponse> call,
                                         Response<pe.edu.appempleoslocal.Network.Dto.EmpresaResponse> response) {
                        appExecutors.ejecutarEnMainThread(() -> {
                            if (response.isSuccessful() && response.body() != null) {
                                // Convertir EmpresaResponse a Empresa
                                Empresa empresa = convertirResponseAEmpresa(response.body());
                                liveData.setValue(Result.success(empresa));
                            } else {
                                String mensajeError = obtenerMensajeError(response);
                                liveData.setValue(Result.error(mensajeError));
                            }
                        });
                    }

                    @Override
                    public void onFailure(Call<pe.edu.appempleoslocal.Network.Dto.EmpresaResponse> call,
                                        Throwable t) {
                        appExecutors.ejecutarEnMainThread(() -> {
                            liveData.setValue(Result.error(t));
                        });
                    }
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
     * Solicita recuperación de contraseña mediante email.
     *
     * @param email Email del usuario
     * @return LiveData con el resultado o error
     */
    public LiveData<Result<Void>> recuperarContrasena(String email) {
        MutableLiveData<Result<Void>> liveData = new MutableLiveData<>();

        // Mostrar estado de carga
        liveData.setValue(Result.loading());

        // Ejecutar en hilo de red
        appExecutors.ejecutarEnNetworkIO(() -> {
            try {
                RecuperarContrasenaRequest request = new RecuperarContrasenaRequest(email);
                Call<MensajeResponse> call = apiService.recuperarContrasena(request);

                call.enqueue(new Callback<MensajeResponse>() {
                    @Override
                    public void onResponse(Call<MensajeResponse> call, Response<MensajeResponse> response) {
                        appExecutors.ejecutarEnMainThread(() -> {
                            if (response.isSuccessful() && response.body() != null) {
                                // Devolver null como datos, solo indica éxito
                                liveData.setValue(Result.success(null));
                            } else {
                                String mensajeError = obtenerMensajeError(response);
                                liveData.setValue(Result.error(mensajeError));
                            }
                        });
                    }

                    @Override
                    public void onFailure(Call<MensajeResponse> call, Throwable t) {
                        appExecutors.ejecutarEnMainThread(() -> {
                            liveData.setValue(Result.error(t));
                        });
                    }
                });
            } catch (Exception e) {
                appExecutors.ejecutarEnMainThread(() -> {
                    liveData.setValue(Result.error(e));
                });
            }
        });

        return liveData;
    }

    // ==================== MÉTODOS AUXILIARES ====================

    /**
     * Convierte PostulanteResponse a Postulante.
     *
     * @param response Response de la API
     * @return Objeto Postulante
     */
    private Postulante convertirResponseAPostulante(
            pe.edu.appempleoslocal.Network.Dto.PostulanteResponse response) {
        Postulante postulante = new Postulante();
        postulante.setId(response.getId());
        postulante.setEmail(response.getEmail());
        postulante.setRol(response.getRol());
        postulante.setTokenFCM(response.getTokenFCM());
        postulante.setFechaRegistro(response.getFechaRegistro());
        postulante.setNombre(response.getNombre());
        postulante.setApellido(response.getApellido());
        postulante.setTipoDocumento(response.getTipoDocumento());
        postulante.setNumeroDocumento(response.getNumeroDocumento());
        postulante.setFechaNacimiento(response.getFechaNacimiento());
        postulante.setTelefono(response.getTelefono());
        postulante.setDepartamento(response.getDepartamento());
        postulante.setProvincia(response.getProvincia());
        postulante.setDistrito(response.getDistrito());
        postulante.setLatitud(response.getLatitud());
        postulante.setLongitud(response.getLongitud());
        postulante.setCvUrl(response.getCvUrl());
        postulante.setFotoUrl(response.getFotoUrl());
        return postulante;
    }

    /**
     * Convierte EmpresaResponse a Empresa.
     *
     * @param response Response de la API
     * @return Objeto Empresa
     */
    private Empresa convertirResponseAEmpresa(
            pe.edu.appempleoslocal.Network.Dto.EmpresaResponse response) {
        Empresa empresa = new Empresa();
        empresa.setId(response.getId());
        empresa.setEmail(response.getEmail());
        empresa.setRol(response.getRol());
        empresa.setTokenFCM(response.getTokenFCM());
        empresa.setFechaRegistro(response.getFechaRegistro());
        empresa.setRuc(response.getRuc());
        empresa.setRazonSocial(response.getRazonSocial());
        empresa.setNombreComercial(response.getNombreComercial());
        empresa.setDescripcion(response.getDescripcion());
        empresa.setTamano(response.getTamano());
        empresa.setLogoUrl(response.getLogoUrl());
        empresa.setSitioWeb(response.getSitioWeb());
        empresa.setTelefono(response.getTelefono());
        empresa.setDepartamento(response.getDepartamento());
        empresa.setProvincia(response.getProvincia());
        empresa.setDistrito(response.getDistrito());
        empresa.setLatitud(response.getLatitud());
        empresa.setLongitud(response.getLongitud());
        empresa.setEstadoSunat(response.getEstadoSunat());
        empresa.setFechaVerificacionSunat(response.getFechaVerificacionSunat());
        empresa.setVerificada(response.getVerificada());
        return empresa;
    }

    /**
     * Extrae el mensaje de error de una Response fallida.
     *
     * @param response Response fallida
     * @return Mensaje de error
     */
    private String obtenerMensajeError(Response<?> response) {
        if (response.code() == 401) {
            return "Email o contraseña incorrectos";
        } else if (response.code() == 409) {
            return "El email ya está registrado";
        } else if (response.code() == 422) {
            return "Datos inválidos. Verifica todos los campos";
        } else if (response.code() == 500) {
            return "Error del servidor. Intenta más tarde";
        } else {
            return "Error en la solicitud: " + response.code();
        }
    }

    @Override
    public String toString() {
        return "AuthRepositorio{" +
                "instancia de repositorio de autenticación" +
                '}';
    }
}

