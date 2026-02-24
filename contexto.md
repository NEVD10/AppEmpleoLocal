# 📱 PROYECTO EMPLEOLOCAL - CONTEXTO COMPLETO PARA COPILOT

Este documento contiene toda la información necesaria para que GitHub Copilot pueda generar el código de la aplicación Android **EmpleoLocal** de manera coherente con la arquitectura definida y las 29 pantallas diseñadas. **Solo contexto, sin código fuente.**

---

## 1. DESCRIPCIÓN GENERAL

Aplicación Android nativa en Java que conecta ofertas laborales con candidatos según **proximidad geográfica**. Consume una API REST desarrollada en **C#** (backend propio) que se encarga de la lógica de negocio y la base de datos **PostgreSQL con PostGIS**.

**Objetivo principal:** Permitir a postulantes encontrar ofertas cercanas, postularse, recibir notificaciones y gestionar su perfil; y a empresas publicar ofertas (desde web) y gestionar postulantes.

---

## 2. ARQUITECTURA MVC

| Capa         | Descripción                                                                 |
|--------------|-----------------------------------------------------------------------------|
| **Controllers** | Activities y Fragments que manejan la interfaz de usuario y la interacción. |
| **Models**      | Entidades (POJOs), Repositorios (encapsulan llamadas a API) y fuentes de datos (Room para offline, Retrofit para red). |
| **Views**       | Layouts XML en `res/layout/`.                                              |

---

## 3. TECNOLOGÍAS Y DEPENDENCIAS PRINCIPALES

| Tecnología               | Uso                                               |
|--------------------------|---------------------------------------------------|
| Java                     | Lenguaje principal                                |
| Retrofit + Gson          | Comunicación con API REST en C#                   |
| Google Maps SDK          | Mapas interactivos y geolocalización              |
| Play Services Location   | Obtención de ubicación actual                     |
| Room                     | Almacenamiento offline de ofertas guardadas       |
| Firebase Cloud Messaging | Notificaciones push                               |
| WorkManager              | Tareas en segundo plano (sincronización, recordatorios) |
| Glide                    | Carga de imágenes (logos, fotos)                  |
| Material Components      | UI con Material Design                            |
| DataStore / SharedPrefs  | Preferencias de usuario (token, radio, etc.)      |
| Google Sign-In           | Autenticación con Google (opcional)               |

---

## 4. ESTRUCTURA COMPLETA DEL PROYECTO (CARPETAS EN MAYÚSCULA)

La estructura sigue el paquete raíz `pe.edu.appempleoslocal`. A continuación se listan todas las carpetas y archivos **sin código**, solo nombres.

```
EmpleoLocal/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/pe/edu/appempleoslocal/
│   │   │   │   ├── Controllers/
│   │   │   │   │   ├── Auth/
│   │   │   │   │   │   ├── LoginActivity.java
│   │   │   │   │   │   ├── SeleccionRolActivity.java
│   │   │   │   │   │   ├── RegistroPostulantePaso1Activity.java
│   │   │   │   │   │   ├── RegistroPostulantePaso2Activity.java
│   │   │   │   │   │   ├── RegistroPostulantePaso3Activity.java
│   │   │   │   │   │   └── RecuperarContrasenaActivity.java
│   │   │   │   │   ├── Postulante/
│   │   │   │   │   │   ├── DashboardPostulanteActivity.java
│   │   │   │   │   │   ├── MapaOfertasActivity.java
│   │   │   │   │   │   ├── FiltrosOfertasActivity.java
│   │   │   │   │   │   ├── DetalleOfertaActivity.java
│   │   │   │   │   │   ├── ConfirmarPostulacionActivity.java
│   │   │   │   │   │   ├── PostulacionExitosaActivity.java
│   │   │   │   │   │   ├── MisPostulacionesActivity.java
│   │   │   │   │   │   ├── OfertasGuardadasActivity.java
│   │   │   │   │   │   ├── CalendarioFeriasActivity.java
│   │   │   │   │   │   ├── PerfilPostulanteActivity.java
│   │   │   │   │   │   ├── EditarDatosPersonalesActivity.java
│   │   │   │   │   │   ├── EditarEnlacesActivity.java
│   │   │   │   │   │   ├── GestionarHabilidadesActivity.java
│   │   │   │   │   │   ├── NotificacionesActivity.java
│   │   │   │   │   │   ├── PerfilEmpresaActivity.java
│   │   │   │   │   │   ├── ResenasEmpresaActivity.java
│   │   │   │   │   │   ├── EmpleosEmpresaActivity.java
│   │   │   │   │   │   ├── CalificarEmpresaActivity.java
│   │   │   │   │   │   └── Adapters/
│   │   │   │   │   │       ├── OfertaAdapter.java
│   │   │   │   │   │       ├── PostulacionAdapter.java
│   │   │   │   │   │       ├── EventoFeriaAdapter.java
│   │   │   │   │   │       ├── NotificacionAdapter.java
│   │   │   │   │   │       ├── HabilidadAdapter.java
│   │   │   │   │   │       └── ResenaAdapter.java
│   │   │   │   │   ├── Empresa/
│   │   │   │   │   │   ├── DashboardEmpresaActivity.java
│   │   │   │   │   │   ├── MisPublicacionesActivity.java
│   │   │   │   │   │   ├── GestionPostulantesActivity.java
│   │   │   │   │   │   ├── CambiarEstadoPostulanteActivity.java
│   │   │   │   │   │   ├── PerfilCandidatoActivity.java
│   │   │   │   │   │   ├── PerfilCorporativoActivity.java
│   │   │   │   │   │   └── Adapters/
│   │   │   │   │   │       ├── PostulanteMinAdapter.java
│   │   │   │   │   │       └── OfertaEmpresaAdapter.java
│   │   │   │   │   └── Admin/
│   │   │   │   │       ├── PanelAdminActivity.java
│   │   │   │   │       └── GestionEmpresasActivity.java
│   │   │   │   │
│   │   │   │   ├── Models/
│   │   │   │   │   ├── Entities/
│   │   │   │   │   │   ├── Usuario.java
│   │   │   │   │   │   ├── Postulante.java
│   │   │   │   │   │   ├── Empresa.java
│   │   │   │   │   │   ├── Oferta.java
│   │   │   │   │   │   ├── Habilidad.java
│   │   │   │   │   │   ├── Postulacion.java
│   │   │   │   │   │   ├── Notificacion.java
│   │   │   │   │   │   ├── FeriaLaboral.java
│   │   │   │   │   │   ├── ResenaEmpresa.java
│   │   │   │   │   │   └── OfertaGuardada.java
│   │   │   │   │   ├── Repositories/
│   │   │   │   │   │   ├── AuthRepositorio.java
│   │   │   │   │   │   ├── PostulanteRepositorio.java
│   │   │   │   │   │   ├── EmpresaRepositorio.java
│   │   │   │   │   │   ├── OfertaRepositorio.java
│   │   │   │   │   │   ├── PostulacionRepositorio.java
│   │   │   │   │   │   ├── NotificacionRepositorio.java
│   │   │   │   │   │   ├── FeriaRepositorio.java
│   │   │   │   │   │   └── ResenaRepositorio.java
│   │   │   │   │   └── Database/
│   │   │   │   │       ├── AppDatabase.java
│   │   │   │   │       ├── Daos/
│   │   │   │   │       │   ├── OfertaGuardadaDao.java (interface)
│   │   │   │   │       │   └── NotificacionDao.java (interface)
│   │   │   │   │       └── Entities/
│   │   │   │   │           ├── OfertaGuardadaEntidad.java
│   │   │   │   │           └── NotificacionEntidad.java
│   │   │   │   │
│   │   │   │   ├── Network/
│   │   │   │   │   ├── ApiClient.java
│   │   │   │   │   ├── ApiService.java (interface)
│   │   │   │   │   └── Dto/
│   │   │   │   │       ├── LoginRequest.java
│   │   │   │   │       ├── LoginResponse.java
│   │   │   │   │       ├── RegistroPostulanteRequest.java
│   │   │   │   │       ├── RegistroEmpresaRequest.java
│   │   │   │   │       ├── OfertaResponse.java
│   │   │   │   │       ├── PostulacionRequest.java
│   │   │   │   │       ├── PostulacionResponse.java
│   │   │   │   │       ├── CalificacionRequest.java
│   │   │   │   │       ├── HabilidadResponse.java
│   │   │   │   │       ├── FeriaResponse.java
│   │   │   │   │       ├── NotificacionResponse.java
│   │   │   │   │       └── ResenaResponse.java
│   │   │   │   │
│   │   │   │   ├── Utils/
│   │   │   │   │   ├── PreferenciasManager.java
│   │   │   │   │   ├── Geolocalizador.java
│   │   │   │   │   ├── CalculadorMatch.java
│   │   │   │   │   ├── Validadores.java
│   │   │   │   │   ├── Constantes.java
│   │   │   │   │   ├── SesionManager.java
│   │   │   │   │   ├── ImageUtils.java
│   │   │   │   │   └── AppExecutors.java
│   │   │   │   │
│   │   │   │   └── Services/
│   │   │   │       └── Firebase/
│   │   │   │           └── MyFirebaseMessagingService.java
│   │   │   │
│   │   │   └── res/
│   │   │       ├── layout/
│   │   │       │   ├── activity_login.xml
│   │   │       │   ├── activity_seleccion_rol.xml
│   │   │       │   ├── activity_registro_postulante_paso1.xml
│   │   │       │   ├── activity_registro_postulante_paso2.xml
│   │   │       │   ├── activity_registro_postulante_paso3.xml
│   │   │       │   ├── activity_recuperar_contrasena.xml
│   │   │       │   ├── activity_dashboard_postulante.xml
│   │   │       │   ├── activity_mapa_ofertas.xml
│   │   │       │   ├── activity_filtros_ofertas.xml
│   │   │       │   ├── activity_detalle_oferta.xml
│   │   │       │   ├── activity_confirmar_postulacion.xml
│   │   │       │   ├── activity_postulacion_exitosa.xml
│   │   │       │   ├── activity_mis_postulaciones.xml
│   │   │       │   ├── activity_ofertas_guardadas.xml
│   │   │       │   ├── activity_calendario_ferias.xml
│   │   │       │   ├── activity_perfil_postulante.xml
│   │   │       │   ├── activity_editar_datos_personales.xml
│   │   │       │   ├── activity_editar_enlaces.xml
│   │   │       │   ├── activity_gestionar_habilidades.xml
│   │   │       │   ├── activity_notificaciones.xml
│   │   │       │   ├── activity_perfil_empresa.xml
│   │   │       │   ├── activity_resenas_empresa.xml
│   │   │       │   ├── activity_empleos_empresa.xml
│   │   │       │   ├── activity_calificar_empresa.xml
│   │   │       │   ├── activity_dashboard_empresa.xml
│   │   │       │   ├── activity_mis_publicaciones.xml
│   │   │       │   ├── activity_gestion_postulantes.xml
│   │   │       │   ├── activity_cambiar_estado_postulante.xml
│   │   │       │   ├── activity_perfil_candidato.xml
│   │   │       │   ├── activity_perfil_corporativo.xml
│   │   │       │   ├── activity_panel_admin.xml
│   │   │       │   ├── activity_gestion_empresas.xml
│   │   │       │   ├── item_oferta.xml
│   │   │       │   ├── item_postulacion.xml
│   │   │       │   ├── item_evento_feria.xml
│   │   │       │   ├── item_notificacion.xml
│   │   │       │   ├── item_habilidad.xml
│   │   │       │   ├── item_resena.xml
│   │   │       │   ├── item_postulante_min.xml
│   │   │       │   └── item_oferta_empresa.xml
│   │   │       │
│   │   │       ├── drawable/
│   │   │       │   ├── ic_logo.xml
│   │   │       │   ├── ic_menu_inicio.xml
│   │   │       │   ├── ic_menu_ofertas.xml
│   │   │       │   ├── ic_menu_eventos.xml
│   │   │       │   ├── ic_menu_perfil.xml
│   │   │       │   ├── ic_notificacion_proximidad.xml
│   │   │       │   ├── ic_notificacion_postulacion.xml
│   │   │       │   ├── ic_notificacion_evento.xml
│   │   │       │   ├── ic_estrella.xml
│   │   │       │   ├── ic_ubicacion.xml
│   │   │       │   ├── ic_telefono.xml
│   │   │       │   ├── ic_correo.xml
│   │   │       │   ├── ic_sitio_web.xml
│   │   │       │   ├── ic_verificado.xml
│   │   │       │   └── ic_guardar.xml
│   │   │       │
│   │   │       ├── values/
│   │   │       │   ├── strings.xml
│   │   │       │   ├── colors.xml
│   │   │       │   ├── themes.xml
│   │   │       │   ├── dimens.xml
│   │   │       │   └── arrays.xml
│   │   │       │
│   │   │       ├── menu/
│   │   │       │   ├── menu_bottom_postulante.xml
│   │   │       │   ├── menu_bottom_empresa.xml
│   │   │       │   └── menu_bottom_admin.xml
│   │   │       │
│   │   │       └── xml/
│   │   │           └── network_security_config.xml
│   │   │
│   │   └── AndroidManifest.xml
│   │
│   └── build.gradle
│
├── build.gradle
├── settings.gradle
├── local.properties
├── proguard-rules.pro
└── .gitignore
```

---

## 5. DESCRIPCIÓN DE CADA PAQUETE Y CLASE

### 5.1 `Controllers`

Contiene todas las **Activities** organizadas por tipo de usuario y funcionalidad. Cada Activity maneja una pantalla específica.

#### `Auth` (autenticación y registro)
- `LoginActivity`: Pantalla de inicio de sesión (email/password y Google Sign-In). Redirige según rol.
- `SeleccionRolActivity`: Pantalla donde el usuario elige entre "Postulante" o "Empresa" antes de registrarse.
- `RegistroPostulantePaso1Activity`: Paso 1 de registro del postulante (datos de cuenta: nombre, apellido, email, contraseña).
- `RegistroPostulantePaso2Activity`: Paso 2 (datos personales: tipo/número documento, fecha nacimiento, teléfono, ubicación).
- `RegistroPostulantePaso3Activity`: Paso 3 (habilidades y subida de CV).
- `RecuperarContrasenaActivity`: (Opcional) Recuperación de contraseña.

#### `Postulante` (pantallas del candidato)
- `DashboardPostulanteActivity`: Vista principal con métricas (vistas, entrevistas, guardadas), postulaciones recientes y próximo evento.
- `MapaOfertasActivity`: Mapa interactivo con ofertas cercanas y lista lateral. Contiene un fragmento para filtros.
- `FiltrosOfertasActivity`: Pantalla de filtros avanzados (radio, salario, modalidad, educación, fecha publicación).
- `DetalleOfertaActivity`: Muestra todos los detalles de una oferta (descripción, requisitos, condiciones, mapa, match).
- `ConfirmarPostulacionActivity`: Checklist de requisitos antes de enviar la postulación (perfil completo, CV, distancia).
- `PostulacionExitosaActivity`: Confirmación de envío exitoso.
- `MisPostulacionesActivity`: Lista de postulaciones con stepper de estados y feedback.
- `OfertasGuardadasActivity`: Ofertas guardadas para ver offline. Muestra indicador de almacenamiento local.
- `CalendarioFeriasActivity`: Calendario con ferias laborales y lista de eventos cercanos.
- `PerfilPostulanteActivity`: Perfil completo (datos personales, habilidades, enlaces, CV). Porcentaje de completado.
- `EditarDatosPersonalesActivity`: Edición de datos personales y ubicación con mapa interactivo.
- `EditarEnlacesActivity`: Edición de enlaces profesionales (GitHub, LinkedIn, portafolio).
- `GestionarHabilidadesActivity`: Selección de habilidades (hard/soft) desde un catálogo.
- `NotificacionesActivity`: Centro de notificaciones segmentadas (todas, proximidad, postulaciones, eventos).
- `PerfilEmpresaActivity`: Vista de perfil de empresa desde el candidato (información general).
- `ResenasEmpresaActivity`: Lista de reseñas de una empresa y desglose de puntuaciones.
- `EmpleosEmpresaActivity`: Lista de vacantes activas de una empresa.
- `CalificarEmpresaActivity`: Formulario para calificar una empresa (salario, ambiente, trato, comentario anónimo).

**Adaptadores dentro de `Postulante/Adapters/`**:
- `OfertaAdapter`: Para RecyclerView de ofertas (en mapa, guardadas, etc.).
- `PostulacionAdapter`: Para lista de postulaciones.
- `EventoFeriaAdapter`: Para lista de ferias.
- `NotificacionAdapter`: Para lista de notificaciones.
- `HabilidadAdapter`: Para selección de habilidades (con checkboxes).
- `ResenaAdapter`: Para lista de reseñas.

#### `Empresa` (pantallas de la empresa)
- `DashboardEmpresaActivity`: Panel con métricas (ofertas activas, postulaciones en revisión, entrevistas), próximas entrevistas y ofertas recientes.
- `MisPublicacionesActivity`: Lista de ofertas publicadas (activas, finalizadas, borradores). Permite ver postulantes por oferta.
- `GestionPostulantesActivity`: Lista de postulantes a una oferta específica (o todos). Filtros por estado y búsqueda.
- `CambiarEstadoPostulanteActivity`: Modal/diálogo para cambiar el estado de un postulante (Enviado, En revisión, Entrevista, Seleccionado, Rechazado).
- `PerfilCandidatoActivity`: Vista detallada de un candidato (datos personales, habilidades, CV, match).
- `PerfilCorporativoActivity`: Perfil público de la empresa (información, ubicación, reseñas, logo).

**Adaptadores dentro de `Empresa/Adapters/`**:
- `PostulanteMinAdapter`: Para lista resumida de postulantes.
- `OfertaEmpresaAdapter`: Para lista de ofertas en "MisPublicaciones".

#### `Admin` (opcional)
- `PanelAdminActivity`: Dashboard de administración (estadísticas, empresas pendientes de verificación).
- `GestionEmpresasActivity`: Lista de empresas, verificación manual de RUC, bloqueo de cuentas.

---

### 5.2 `Models`

#### `Entities` (POJOs)
Cada clase refleja una tabla de la base de datos (mapeo con Gson y Room). Atributos en **formato Java** (camelCase) pero aquí se listan conceptualmente.

| Clase               | Atributos (resumen) |
|---------------------|---------------------|
| `Usuario`           | id, email, password (no se guarda), rol, tokenFCM, fechaRegistro |
| `Postulante`        | hereda de Usuario + nombre, apellido, tipoDocumento, numeroDocumento, fechaNacimiento, telefono, departamento, provincia, distrito, latitud, longitud, cvUrl, fotoUrl |
| `Empresa`           | hereda de Usuario + ruc, razonSocial, nombreComercial, descripcion, tamano, logoUrl, sitioWeb, telefono, departamento, provincia, distrito, latitud, longitud, estadoSunat, fechaVerificacionSunat, verificada |
| `Oferta`            | id, empresaId, titulo, area, vacantes, descripcion, modalidad, jornada, salarioMin, salarioMax, moneda, experienciaRequerida, educacionMinima, departamento, provincia, distrito, latitud, longitud, fechaPublicacion, fechaExpiracion, estado |
| `Habilidad`         | id, nombre, tipo |
| `Postulacion`       | id, postulanteId, ofertaId, fechaPostulacion, estado, fechaActualizacion, feedback, cvUsado, telefonoContacto |
| `Notificacion`      | id, usuarioId, tipo, titulo, contenido, data (JSON), leida, fechaCreacion, fechaExpiracion |
| `FeriaLaboral`      | id, titulo, organizador, descripcion, fecha, horaInicio, horaFin, direccion, departamento, provincia, distrito, latitud, longitud, linkMasInfo, fuente |
| `ResenaEmpresa`     | id, empresaId, postulanteId, puntajeSalario, puntajeAmbiente, puntajeTrato, comentario, fecha, anonimo |
| `OfertaGuardada`    | id, postulanteId, ofertaId, fechaGuardado, sincronizado, ofertaData (JSON) |

**Relaciones** (no se modelan directamente en las entidades, sino en los repositorios y en la API):
- Postulante N - M Habilidad (tabla `PostulanteHabilidad` en backend)
- Oferta N - M Habilidad (tabla `OfertaHabilidad` en backend)

#### `Repositories`
Cada repositorio encapsula las llamadas a la API y, cuando corresponde, a la base de datos local (Room). Deben devolver `LiveData` o usar callbacks.

| Repositorio            | Métodos principales |
|------------------------|---------------------|
| `AuthRepositorio`      | login, registroPostulante, registroEmpresa, recuperarContrasena, logout |
| `PostulanteRepositorio`| obtenerPerfil, actualizarPerfil, subirCV, obtenerHabilidades, actualizarHabilidades |
| `EmpresaRepositorio`   | obtenerPerfil, actualizarPerfil, verificarRUC, obtenerOfertas, obtenerResenas |
| `OfertaRepositorio`    | obtenerOfertasCercanas(lat, lon, radio, filtros), obtenerDetalle, guardarOfertaOffline, obtenerOfertasGuardadas, eliminarOfertaGuardada |
| `PostulacionRepositorio`| crearPostulacion, obtenerPostulacionesPorPostulante, obtenerPostulacionesPorOferta, cambiarEstado |
| `NotificacionRepositorio`| obtenerNotificaciones, marcarComoLeida, eliminarNotificacion |
| `FeriaRepositorio`      | obtenerFeriasCercanas(lat, lon, radio), obtenerDetalleFeria |
| `ResenaRepositorio`     | obtenerResenasPorEmpresa, crearResena |

#### `Database` (Room)
- `AppDatabase`: Clase abstracta que extiende `RoomDatabase`. Define los DAOs.
- `Daos/`:
  - `OfertaGuardadaDao` (interface): métodos `insert`, `delete`, `getAll`, `getByOfertaId`, etc.
  - `NotificacionDao` (interface): para guardar notificaciones localmente (opcional).
- `Entities/`:
  - `OfertaGuardadaEntidad`: igual que `OfertaGuardada` pero con anotaciones de Room (@Entity, @PrimaryKey).
  - `NotificacionEntidad`: similar para notificaciones.

---

### 5.3 `Network`

- `ApiClient`: Configuración de Retrofit (base URL, interceptores, convertidores). Singleton.
- `ApiService` (interface): Define todos los endpoints de la API con anotaciones Retrofit (ej. `@POST("auth/login") Call<LoginResponse> login(@Body LoginRequest request)`).
- `Dto/`: Clases para las peticiones y respuestas de la API. Deben coincidir con los modelos del backend en C#.

Lista de DTOs necesarios (pueden variar según la API real):

| DTO                        | Uso |
|----------------------------|-----|
| `LoginRequest`             | email, password |
| `LoginResponse`            | token (String), usuario (Usuario o Postulante/Empresa) |
| `RegistroPostulanteRequest`| todos los datos del postulante (sin id) |
| `RegistroEmpresaRequest`   | todos los datos de la empresa (sin id) |
| `OfertaResponse`           | igual que la entidad Oferta |
| `PostulacionRequest`       | ofertaId, telefonoContacto (opcional) |
| `PostulacionResponse`      | igual que entidad Postulacion + nombrePostulante, tituloOferta |
| `CalificacionRequest`      | empresaId, puntajeSalario, puntajeAmbiente, puntajeTrato, comentario, anonimo |
| `HabilidadResponse`        | id, nombre, tipo |
| `FeriaResponse`            | igual que entidad FeriaLaboral |
| `NotificacionResponse`     | igual que entidad Notificacion |
| `ResenaResponse`           | igual que entidad ResenaEmpresa + nombrePostulante (si no es anónimo) |

---

### 5.4 `Utils`

Clases de utilidad estáticas o con métodos de ayuda.

| Clase                  | Descripción |
|------------------------|-------------|
| `PreferenciasManager`  | Guarda y recupera preferencias (token, rol, radio de búsqueda, último usuario) usando DataStore/SharedPreferences. |
| `Geolocalizador`       | Obtiene la última ubicación conocida (FusedLocationProviderClient), calcula distancia entre dos puntos (fórmula de Haversine), geocodifica direcciones. Maneja permisos. |
| `CalculadorMatch`      | Implementa algoritmo de matching: 40% ubicación, 30% habilidades, 20% educación, 10% experiencia. Recibe perfil de postulante y oferta, devuelve porcentaje. |
| `Validadores`          | Métodos estáticos: `esEmailValido()`, `esDNIValido()`, `esTelefonoValido()`, `esContrasenaSegura()`, etc. |
| `Constantes`           | Almacena valores fijos: `BASE_URL`, `GOOGLE_MAPS_API_KEY`, códigos de estado de postulación (ej. "ENVIADO"), tipos de notificación. |
| `SesionManager`        | Singleton que mantiene el usuario actual (objeto) y el token JWT en memoria. Provee métodos para login/logout. |
| `ImageUtils`           | Carga imágenes con Glide, redondea esquinas, etc. |
| `AppExecutors`         | Manejador de hilos (diskIO, networkIO, mainThread) para ejecutar tareas en segundo plano. |

---

### 5.5 `Services`

- `Firebase/MyFirebaseMessagingService`: Extiende `FirebaseMessagingService`. Recibe notificaciones push, las muestra en la barra de estado y las guarda en la base de local (opcional). También maneja la actualización del token FCM en el backend.

---

## 6. RECURSOS (`res`)

### 6.1 Layouts (29 Activities + items)

Se listan en la estructura. Cada Activity tiene su layout correspondiente. Los nombres son descriptivos.

### 6.2 Drawables

Iconos vectoriales en XML necesarios para la interfaz:
- `ic_logo.xml`: logo de la app.
- `ic_menu_inicio`, `ic_menu_ofertas`, `ic_menu_eventos`, `ic_menu_perfil`: para bottom navigation.
- `ic_notificacion_proximidad`, `ic_notificacion_postulacion`, `ic_notificacion_evento`: iconos por tipo de notificación.
- `ic_estrella`: para calificaciones.
- `ic_ubicacion`, `ic_telefono`, `ic_correo`, `ic_sitio_web`: para datos de contacto.
- `ic_verificado`: badge para empresas verificadas.
- `ic_guardar`: para guardar oferta.

### 6.3 Values

- `strings.xml`: todos los textos de la app.
- `colors.xml`: paleta de colores (primario, secundario, error, etc.).
- `themes.xml`: temas de la app (hereda de MaterialComponents).
- `dimens.xml`: dimensiones (márgenes, tamaños de texto, alturas).
- `arrays.xml`: arreglos para spinners (tipos de documento, niveles educativos, etc.).

### 6.4 Menu

- `menu_bottom_postulante.xml`: opciones: Inicio, Empleos, Eventos, Perfil.
- `menu_bottom_empresa.xml`: opciones: Inicio, Ofertas, Postulantes, Ajustes.
- `menu_bottom_admin.xml`: opciones: Panel, Empresas, Denuncias, Ajustes.

### 6.5 XML

- `network_security_config.xml`: configuración para permitir tráfico HTTP (si la API no usa HTTPS en desarrollo).

---

## 7. ANDROIDMANIFEST.XML

Debe incluir:
- Permisos: `INTERNET`, `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`.
- Declaración de todas las Activities.
- Meta-data para Google Maps API key:  
  `<meta-data android:name="com.google.android.geo.API_KEY" android:value="@string/google_maps_key" />`
- Servicio de Firebase: `<service android:name=".Services.Firebase.MyFirebaseMessagingService" android:exported="false"> <intent-filter> <action android:name="com.google.firebase.MESSAGING_EVENT" /> </intent-filter> </service>`
- Configuración de seguridad de red (si se usa): `android:networkSecurityConfig="@xml/network_security_config"`.

---

## 8. DEPENDENCIAS GRADLE (Module: app)

```gradle
dependencies {
    // AndroidX
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.9.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'androidx.recyclerview:recyclerview:1.3.0'
    implementation 'androidx.cardview:cardview:1.0.0'

    // Retrofit
    implementation 'com.squareup.retrofit2:retrofit:2.9.0'
    implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
    implementation 'com.squareup.okhttp3:logging-interceptor:4.11.0'

    // Google Maps & Location
    implementation 'com.google.android.gms:play-services-maps:18.2.0'
    implementation 'com.google.android.gms:play-services-location:21.0.1'

    // Room
    implementation 'androidx.room:room-runtime:2.5.2'
    annotationProcessor 'androidx.room:room-compiler:2.5.2'

    // Firebase
    implementation 'com.google.firebase:firebase-messaging:23.2.1'

    // Glide
    implementation 'com.github.bumptech.glide:glide:4.15.1'
    annotationProcessor 'com.github.bumptech.glide:compiler:4.15.1'

    // DataStore
    implementation 'androidx.datastore:datastore-preferences:1.0.0'

    // Google Sign-In (opcional)
    implementation 'com.google.android.gms:play-services-auth:20.7.0'

    // WorkManager (opcional)
    implementation 'androidx.work:work-runtime:2.8.1'
}
```

---

## 9. ENDPOINTS DE LA API (C#) – DETALLE

La app consumirá los siguientes endpoints. La URL base se define en `Constantes.BASE_URL`.

### 9.1 Auth

| Método | Endpoint                     | Request                  | Response                 |
|--------|------------------------------|--------------------------|--------------------------|
| POST   | /api/auth/login              | `LoginRequest`           | `LoginResponse`          |
| POST   | /api/auth/registro/postulante| `RegistroPostulanteRequest` | `PostulanteResponse`   |
| POST   | /api/auth/registro/empresa   | `RegistroEmpresaRequest` | `EmpresaResponse`        |
| POST   | /api/auth/recuperar          | `RecuperarRequest` (email) | `MensajeResponse`      |

### 9.2 Postulantes

| Método | Endpoint                          | Request                  | Response                 |
|--------|-----------------------------------|--------------------------|--------------------------|
| GET    | /api/postulante/{id}              | -                        | `PostulanteResponse`     |
| PUT    | /api/postulante/{id}              | `PostulanteUpdateRequest`| `PostulanteResponse`     |
| POST   | /api/postulante/{id}/cv           | Multipart (archivo)      | `String` (URL del CV)    |
| GET    | /api/postulante/{id}/habilidades  | -                        | `List<HabilidadResponse>`|
| POST   | /api/postulante/{id}/habilidades  | `List<String>` (ids)     | `List<HabilidadResponse>`|

### 9.3 Empresas

| Método | Endpoint                          | Request                  | Response                 |
|--------|-----------------------------------|--------------------------|--------------------------|
| GET    | /api/empresa/{id}                 | -                        | `EmpresaResponse`        |
| PUT    | /api/empresa/{id}                 | `EmpresaUpdateRequest`   | `EmpresaResponse`        |
| GET    | /api/empresa/{id}/ofertas         | -                        | `List<OfertaResponse>`   |
| GET    | /api/empresa/{id}/reseñas         | -                        | `List<ResenaResponse>`   |
| POST   | /api/empresa/verificar-ruc        | `VerificarRucRequest`    | `VerificarRucResponse`   |

### 9.4 Ofertas

| Método | Endpoint                          | Parámetros query         | Response                 |
|--------|-----------------------------------|---------------------------|--------------------------|
| GET    | /api/ofertas                      | lat, lon, radio, modalidad, salarioMin, salarioMax, educacion, fecha | `List<OfertaResponse>` |
| GET    | /api/ofertas/{id}                 | -                         | `OfertaResponse`         |
| GET    | /api/ofertas/{id}/postulaciones   | -                         | `List<PostulacionResponse>`|

### 9.5 Postulaciones

| Método | Endpoint                          | Request                  | Response                 |
|--------|-----------------------------------|--------------------------|--------------------------|
| POST   | /api/postulaciones                | `PostulacionRequest`     | `PostulacionResponse`    |
| GET    | /api/postulaciones/postulante/{id}| -                        | `List<PostulacionResponse>`|
| PUT    | /api/postulaciones/{id}/estado    | `CambiarEstadoRequest`   | `PostulacionResponse`    |

### 9.6 Ferias

| Método | Endpoint                          | Parámetros query         | Response                 |
|--------|-----------------------------------|---------------------------|--------------------------|
| GET    | /api/ferias                       | lat, lon, radio          | `List<FeriaResponse>`    |
| GET    | /api/ferias/{id}                  | -                         | `FeriaResponse`          |

### 9.7 Notificaciones

| Método | Endpoint                          | Request                  | Response                 |
|--------|-----------------------------------|--------------------------|--------------------------|
| GET    | /api/notificaciones/usuario/{id}  | -                        | `List<NotificacionResponse>`|
| PUT    | /api/notificaciones/{id}/leida    | -                        | `MensajeResponse`        |

### 9.8 Reseñas

| Método | Endpoint                          | Request                  | Response                 |
|--------|-----------------------------------|--------------------------|--------------------------|
| GET    | /api/resenas/empresa/{id}         | -                        | `List<ResenaResponse>`   |
| POST   | /api/resenas                      | `CalificacionRequest`    | `ResenaResponse`         |

### 9.9 Habilidades (catálogo)

| Método | Endpoint                          | Request                  | Response                 |
|--------|-----------------------------------|--------------------------|--------------------------|
| GET    | /api/habilidades                  | -                        | `List<HabilidadResponse>`|

---

## 10. PATRONES Y BUENAS PRÁCTICAS

- **Repositorios**: Cada repositorio debe ser singleton y devolver `LiveData` (o usar `Callback`). Manejar estados de carga y error.
- **Sesión**: `SesionManager` mantiene el objeto `Usuario` y el token JWT en memoria. El token se inyecta en las peticiones Retrofit mediante un interceptor (`AuthInterceptor`).
- **Preferencias**: Usar `PreferenciasManager` basado en DataStore para guardar token, rol, radio de búsqueda, etc.
- **Geolocalización**: Solicitar permisos en tiempo de ejecución. Usar `Geolocalizador` para obtener ubicación de forma eficiente.
- **Matching**: El algoritmo se implementa en `CalculadorMatch`. Puede ejecutarse localmente con los datos de la oferta y el perfil del postulante.
- **Offline**: Solo las ofertas guardadas se almacenan en Room. Al guardar, se guarda el JSON de la oferta (`ofertaData`) para poder mostrarla sin conexión.
- **Notificaciones push**: Al recibir una notificación, actualizar el contador en la base de datos local y mostrar la notificación. Si la app está en primer plano, mostrar un diálogo o snackbar.
- **Validaciones**: Todas las validaciones de formulario se hacen en las Activities usando `Validadores` antes de llamar al repositorio.
- **Constantes**: Centralizar en `Constantes.java` todas las claves, URLs y valores fijos.
- **Navegación**: Usar Intents explícitos con extras. Para pasar objetos grandes, usar `Gson` para convertirlos a JSON y pasarlos como String.

---

## 11. CONFIGURACIÓN INICIAL (PASOS)

1. **Clonar repositorio** y abrir en Android Studio.
2. **Agregar archivo `google-services.json`** en la carpeta `app/` (desde Firebase Console).
3. **Obtener API Key de Google Maps** en Google Cloud Console, habilitar Maps SDK for Android y Places API. Colocar la clave en `strings.xml` como `google_maps_key`.
4. **Configurar la URL base** en `Constantes.java`: `public static final String BASE_URL = "http://10.0.2.2:5000/api/";` (para emulador) o la IP del servidor de desarrollo.
5. **Sincronizar Gradle** y ejecutar la app.

---

## 12. LISTA DE VERIFICACIÓN DE PANTALLAS (29)

| #  | Activity                                      | Layout                                      |
|----|-----------------------------------------------|---------------------------------------------|
| 1  | LoginActivity                                 | activity_login.xml                          |
| 2  | SeleccionRolActivity                          | activity_seleccion_rol.xml                  |
| 3  | RegistroPostulantePaso1Activity               | activity_registro_postulante_paso1.xml      |
| 4  | RegistroPostulantePaso2Activity               | activity_registro_postulante_paso2.xml      |
| 5  | RegistroPostulantePaso3Activity               | activity_registro_postulante_paso3.xml      |
| 6  | DashboardPostulanteActivity                   | activity_dashboard_postulante.xml           |
| 7  | NotificacionesActivity                        | activity_notificaciones.xml                  |
| 8  | MisPostulacionesActivity                      | activity_mis_postulaciones.xml              |
| 9  | OfertasGuardadasActivity                      | activity_ofertas_guardadas.xml              |
|10  | CalendarioFeriasActivity                       | activity_calendario_ferias.xml              |
|11  | PerfilPostulanteActivity                       | activity_perfil_postulante.xml              |
|12  | EditarDatosPersonalesActivity                  | activity_editar_datos_personales.xml        |
|13  | EditarEnlacesActivity                          | activity_editar_enlaces.xml                  |
|14  | GestionarHabilidadesActivity                   | activity_gestionar_habilidades.xml          |
|15  | MapaOfertasActivity                            | activity_mapa_ofertas.xml                   |
|16  | FiltrosOfertasActivity                         | activity_filtros_ofertas.xml                |
|17  | DetalleOfertaActivity                          | activity_detalle_oferta.xml                 |
|18  | ConfirmarPostulacionActivity                   | activity_confirmar_postulacion.xml          |
|19  | PostulacionExitosaActivity                     | activity_postulacion_exitosa.xml            |
|20  | PerfilEmpresaActivity                          | activity_perfil_empresa.xml                 |
|21  | ResenasEmpresaActivity                         | activity_resenas_empresa.xml                |
|22  | EmpleosEmpresaActivity                         | activity_empleos_empresa.xml                |
|23  | CalificarEmpresaActivity                       | activity_calificar_empresa.xml              |
|24  | DashboardEmpresaActivity                       | activity_dashboard_empresa.xml              |
|25  | MisPublicacionesActivity                       | activity_mis_publicaciones.xml              |
|26  | GestionPostulantesActivity                     | activity_gestion_postulantes.xml            |
|27  | CambiarEstadoPostulanteActivity                | activity_cambiar_estado_postulante.xml      |
|28  | PerfilCandidatoActivity                        | activity_perfil_candidato.xml               |
|29  | PerfilCorporativoActivity                      | activity_perfil_corporativo.xml             |

---

## 13. ADAPTADORES (TOTAL 8)

**Postulante/Adapters**
- `OfertaAdapter`
- `PostulacionAdapter`
- `EventoFeriaAdapter`
- `NotificacionAdapter`
- `HabilidadAdapter`
- `ResenaAdapter`

**Empresa/Adapters**
- `PostulanteMinAdapter`
- `OfertaEmpresaAdapter`

---

## 14. NOTAS IMPORTANTES PARA COPILOT

- **Nombres de clases y paquetes**: Siempre en español y con mayúscula inicial (ej. `LoginActivity`, `OfertaRepositorio`).
- **Layouts**: Los IDs de las vistas deben seguir el patrón `snake_case` (ej. `text_view_titulo`, `button_postular`).
- **Manejo de errores**: Mostrar `Snackbar` con mensajes amigables.
- **Progreso**: Usar `ProgressBar` o `SwipeRefreshLayout` para indicar carga.
- **LiveData**: Los repositorios exponen `LiveData` que las Activities observan.
- **Inyección de dependencias**: No se usa Dagger/Hilt por simplicidad; se usan singletons manuales.

---

Este documento contiene **todo el contexto necesario** para que Copilot genere el código de manera consistente. ¡A programar!