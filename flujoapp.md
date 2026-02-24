Perfecto. Ahora voy a consolidar y detallar el flujo completo de las **14 pantallas del postulante** que me has compartido. Para cada pantalla, describiré:

- **Nombre de la pantalla**
- **Propósito**
- **Componentes principales**
- **Acciones del usuario**
- **Validaciones y lógica asociada**
- **Conexiones con otras pantallas**

De esta manera tendrás un documento de especificación funcional claro y listo para implementar.

---

# FLUJO DETALLADO DEL POSTULANTE - EMPLEOLOCAL

## MÓDULO DE ACCESO Y REGISTRO

---

### PANTALLA 1: INICIO DE SESIÓN
**Nombre en archivo:** `image.png` (primera)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Autenticar usuarios existentes en la plataforma |
| **Componentes** | • Campo de correo electrónico<br>• Campo de contraseña<br>• Enlace "¿Olvidaste tu contraseña?"<br>• Botón "Iniciar Sesión"<br>• Botón "Continuar con Google"<br>• Enlace "Regístrate" |
| **Acciones** | 1. Ingresar email y contraseña<br>2. Hacer clic en "Iniciar Sesión"<br>3. O hacer clic en "Continuar con Google" para OAuth<br>4. Si olvidó contraseña, hacer clic en el enlace |
| **Validaciones** | • Email: formato válido (xxx@yyy.zzz)<br>• Contraseña: no vacía<br>• Al enviar, validar credenciales contra BD |
| **Feedback** | • Mostrar error si credenciales incorrectas<br>• Mostrar indicador de carga mientras se procesa |
| **Destino** | • Éxito: Redirige al Dashboard del postulante (Pantalla 6)<br>• "Regístrate": Va a Pantalla 2<br> |

---

### PANTALLA 2: SELECCIÓN DE ROL
**Nombre en archivo:** `image.png` (segunda)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Permitir al usuario elegir su perfil en la plataforma |
| **Componentes** | • Tarjeta "Soy Postulante" con descripción<br>• Tarjeta "Soy Empresa" con descripción<br>• Botón "Continuar →" (deshabilitado inicialmente) |
| **Acciones** | 1. Hacer clic en una tarjeta para seleccionar rol<br>2. La tarjeta seleccionada cambia visualmente (borde, sombra)<br>3. Hacer clic en "Continuar" |
| **Validaciones** | • Debe haber un rol seleccionado para habilitar el botón |
| **Destino** | • Postulante: Va a Pantalla 3 (Registro paso 1)<br>• Empresa: Va al flujo de registro de empresa (no mostrado aún) |

---

### PANTALLA 3: REGISTRO POSTULANTE - PASO 1/3 (CREAR CUENTA)
**Nombre en archivo:** `image.png` (tercera)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Crear credenciales de acceso para el postulante |
| **Componentes** | • Indicador de progreso "PASO 1 DE 3"<br>• Campo "Nombre"<br>• Campo "Apellido"<br>• Campo "Correo electrónico"<br>• Campo "Contraseña" con requisito (mín. 8 caracteres)<br>• Campo "Confirmar contraseña"<br>• Botón "SIGUIENTE" |
| **Acciones** | 1. Completar todos los campos<br>2. Hacer clic en "SIGUIENTE" |
| **Validaciones** | • Nombre: solo texto, mínimo 2 caracteres<br>• Apellido: solo texto, mínimo 2 caracteres<br>• Email: formato válido y no duplicado en BD<br>• Contraseña: mínimo 8 caracteres (ideal: al menos 1 mayúscula, 1 número)<br>• Confirmar contraseña: debe coincidir con contraseña<br>• Botón "SIGUIENTE" se habilita solo si todo es válido |
| **Feedback** | • Mensajes de error debajo de cada campo (ej. "El email ya está registrado")<br>• Indicador visual de fortaleza de contraseña (opcional pero recomendado) |
| **Destino** | • Éxito: Guarda datos en sesión temporal y va a Pantalla 4 |

---

### PANTALLA 4: REGISTRO POSTULANTE - PASO 2/3 (DATOS PERSONALES Y UBICACIÓN)
**Nombre en archivo:** `image.png` (cuarta)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Completar información personal y de residencia |
| **Componentes** | • Indicador "PASO 2 DE 3"<br>• Campo "Tipo de documento" (dropdown: DNI, RUC, CE)<br>• Campo "Número de documento"<br>• Campo "Fecha de nacimiento" (date picker)<br>• Campo "Teléfono móvil" (con prefijo +51)<br>• Selector "Departamento" (dropdown)<br>• Selector "Provincia" (dropdown, depende de Departamento)<br>• Selector "Distrito" (dropdown, depende de Provincia)<br>• Botón "Seleccionar ubicación" para coordenadas (opcional)<br>• Botones "ANTERIOR" y "SIGUIENTE" |
| **Acciones** | 1. Seleccionar tipo de documento e ingresar número<br>2. Seleccionar fecha de nacimiento<br>3. Ingresar teléfono<br>4. Seleccionar ubicación (Departamento > Provincia > Distrito)<br>5. Opcional: hacer clic en "Seleccionar ubicación" para ajustar coordenadas en mapa<br>6. Hacer clic en "SIGUIENTE" |
| **Validaciones** | • Tipo documento: obligatorio<br>• Número documento: según tipo (DNI=8 dígitos, RUC=11, CE=12)<br>• Fecha nacimiento: mayor de 18 años<br>• Teléfono: 9 dígitos después de +51, solo números<br>• Departamento/Provincia/Distrito: obligatorios<br>• Coordenadas: opcionales, pero si se seleccionan deben ser válidas |
| **Feedback** | • Mensajes de error en cada campo si no cumple<br>• Si se usa "Seleccionar ubicación", abrir mapa para pin |
| **Destino** | • "ANTERIOR": vuelve a Pantalla 3 (datos conservados)<br>• "SIGUIENTE": guarda datos y va a Pantalla 5 |

---

### PANTALLA 5: REGISTRO POSTULANTE - PASO 3/3 (HABILIDADES Y CV)
**Nombre en archivo:** `image.png` (quinta)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Capturar habilidades del candidato y subir su CV |
| **Componentes** | • Indicador "PASO 3 DE 3"<br>• Buscador "Buscar habilidades..."<br>• Lista de habilidades con checkboxes (predefinidas)<br>• Sección "CURRÍCULUM VITAE" con botón "Elegir archivo PDF"<br>• Texto indicador "PDF MÁX. 5MB"<br>• Botón "Completar Registro"<br>• Enlace "Volver al paso anterior" |
| **Acciones** | 1. Buscar y seleccionar habilidades (múltiples)<br>2. Subir archivo PDF (opcional pero recomendado)<br>3. Hacer clic en "Completar Registro" |
| **Validaciones** | • Al menos 1 habilidad seleccionada (opcional pero recomendable)<br>• Archivo: formato PDF, tamaño ≤ 5MB<br>• Si no se sube CV, se permite continuar pero se advertirá que el perfil estará incompleto |
| **Feedback** | • Confirmación de archivo subido (nombre del archivo)<br>• Indicador de progreso de subida |
| **Destino** | • Éxito: Crea el usuario en BD y redirige a Pantalla 6 (Dashboard)<br>• "Volver": va a Pantalla 4 |

**Nota importante:** En este flujo faltan **formación académica**, **experiencia laboral** e **idiomas**. Sugiero que después del registro, en el dashboard, se incentiva al usuario a completar su perfil con estas secciones. Alternativamente, podrían ser pasos adicionales (4/5 y 5/5) como en el flujo original.

---

## MÓDULO DE DASHBOARD Y GESTIÓN

---

### PANTALLA 6: DASHBOARD DEL POSTULANTE (INICIO)
**Nombre en archivo:** `image.png` (sexta)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Mostrar resumen de actividad y acceso rápido a funciones principales |
| **Componentes** | • Cabecera con saludo "Hola, Juan Pérez"<br>• Tarjetas de métricas: "Vistas 45", "Entrevistas 3", "Guardadas 8"<br>• Sección "Postulaciones Recientes" con lista de ofertas y estados<br>• Enlace "Ver todo" en postulaciones<br>• Sección "Próximos Eventos" con tarjeta destacada<br>• Barra de navegación inferior: Inicio, Empleos, Eventos, Perfil |
| **Acciones** | 1. Hacer clic en una postulación para ver detalle (Pantalla 11)<br>2. Hacer clic en "Ver todo" para ir a Mis Postulaciones (Pantalla 8)<br>3. Hacer clic en evento destacado para ver detalles<br>4. Usar barra inferior para navegar |
| **Validaciones** | • Datos en tiempo real desde BD<br>• Las postulaciones recientes muestran máximo 4 |
| **Feedback** | • Los estados tienen colores distintivos (ej. Enviada: gris, Entrevista: verde) |
| **Destino** | • Postulación → Pantalla 11 (Detalle de oferta)<br>• "Ver todo" → Pantalla 8 (Mis Postulaciones)<br>• "Empleos" → Pantalla de exploración (no mostrada aún)<br>• "Eventos" → Pantalla 10 (Calendario de Ferias)<br>• "Perfil" → Pantalla 11 (Mi Perfil) |

---

### PANTALLA 7: NOTIFICACIONES
**Nombre en archivo:** `image.png` (séptima)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Centralizar todas las notificaciones del sistema |
| **Componentes** | • Título "Notificaciones"<br>• Pestañas: "Todas | Proximidad | Postulaciones"<br>• Lista de notificaciones agrupadas por tipo<br>• Cada notificación incluye: icono, título, descripción, tiempo, acciones |
| **Tipos de notificación** | • **Proximidad**: ofertas cercanas con match score<br>• **Actualizaciones**: cambios en estado de postulación<br>• **Eventos**: recordatorios de ferias |
| **Acciones** | 1. Hacer clic en una notificación para ver detalle<br>2. En notificaciones de proximidad: "Ver oferta"<br>3. En actualizaciones: "Programar Llamada" (si aplica)<br>4. En eventos: "Ignorar" o "Ver Detalles" |
| **Validaciones** | • Las notificaciones se marcan como leídas al abrirse<br>• Las de proximidad se generan cuando hay match >70% en radio de 5km |
| **Feedback** | • Indicador de notificaciones no leídas en el icono de la barra |
| **Destino** | • "Ver oferta" → Pantalla de detalle de oferta (no mostrada)<br>• "Ver Detalles" (evento) → Pantalla 10 (Calendario) |

---

### PANTALLA 8: MIS POSTULACIONES
**Nombre en archivo:** `image.png` (octava)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Gestionar y dar seguimiento a todas las postulaciones realizadas |
| **Componentes** | • Título "Mis Postulaciones"<br>• Pestañas: "Todas | En curso | Finalizadas"<br>• Lista de postulaciones con:<br>  - Título y empresa<br>  - Estado global (ACTIVA, NO SELECCIONADO, OFERTA RECIBIDA)<br>  - Stepper de 4 estados con el actual resaltado<br>  - Mensaje de feedback adicional<br>  - Enlace "Ver detalles", "Ver motivo" o "Ver oferta" |
| **Acciones** | 1. Cambiar entre pestañas para filtrar<br>2. Hacer clic en una postulación para ver detalle<br>3. Hacer clic en "Ver motivo" para ver feedback de rechazo<br>4. Hacer clic en "Ver oferta" para ofertas recibidas |
| **Validaciones** | • Los estados del stepper varían según el progreso real<br>• "Ver motivo" solo disponible si estado es rechazado |
| **Feedback** | • Colores distintos para cada estado (verde: completado, gris: pendiente)<br>• Mensajes claros de feedback |
| **Destino** | • "Ver detalles" → Pantalla de detalle de postulación (no mostrada)<br>• "Ver oferta" → Pantalla de detalle de oferta |

---

### PANTALLA 9: OFERTAS GUARDADAS
**Nombre en archivo:** `image.png` (novena)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Ver ofertas guardadas, incluyendo las disponibles offline |
| **Componentes** | • Título "Ofertas Guardadas"<br>• Pestañas: "Todo | Recientes | Guardado Local"<br>• Lista de ofertas con:<br>  - Etiqueta de disponibilidad (CACHED, DISPONIBLE OFFLINE)<br>  - Título, empresa, salario, descripción corta<br>  - Fecha de guardado<br>  - Botón "Ver Detalle"<br>• Indicador de almacenamiento local (ej. "3 ofertas guardadas (0.4 MB de 50 MB)")<br>• Botón "Sincronizar ahora" |
| **Acciones** | 1. Filtrar por pestañas<br>2. Hacer clic en "Ver Detalle" para ver oferta completa<br>3. Hacer clic en "Sincronizar ahora" para actualizar datos offline |
| **Validaciones** | • Las ofertas en "Guardado Local" deben estar disponibles sin conexión<br>• El espacio usado no debe exceder el límite configurado (50 MB) |
| **Feedback** | • Si se ve una oferta offline, mostrar indicador de "modo offline"<br>• Al sincronizar, mostrar progreso |
| **Destino** | • "Ver Detalle" → Pantalla de detalle de oferta |

---

### PANTALLA 10: CALENDARIO DE FERIAS
**Nombre en archivo:** `image.png` (décima)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Visualizar ferias laborales y eventos cercanos en formato calendario |
| **Componentes** | • Título "Calendario de Ferias"<br>• Vista de calendario mensual (días de la semana)<br>• Lista de eventos debajo con:<br>  - Nombre del evento y organizador<br>  - Distancia desde la ubicación del usuario<br>  - Horario<br>  - Botones "Avisar" y "Mapa"<br>• Barra de navegación inferior |
| **Acciones** | 1. Navegar entre meses en el calendario<br>2. Hacer clic en un día para ver eventos de ese día (opcional)<br>3. En cada evento: hacer clic en "Avisar" para recordatorio<br>4. Hacer clic en "Mapa" para ver ubicación en Google Maps |
| **Validaciones** | • Los eventos se obtienen de API Ministerio de Trabajo + otros<br>• La distancia se calcula con coordenadas del usuario y del evento |
| **Feedback** | • Los días con eventos deben tener un indicador visual (punto, círculo)<br>• Al hacer clic en "Avisar", agregar al calendario del dispositivo |
| **Destino** | • "Mapa" → Abre Google Maps con la ubicación del evento |

---

### PANTALLA 11: MI PERFIL
**Nombre en archivo:** `image.png` (undécima)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Visualizar y gestionar el perfil completo del postulante |
| **Componentes** | • Cabecera: nombre, título profesional, ubicación<br>• Indicador de "PERFIL COMPLETO" con porcentaje y sugerencia<br>• Sección "Datos Personales" (DNI, nacimiento, email, teléfono, dirección)<br>• Sección "Habilidades y Competencias" (tags)<br>• Sección "Enlaces Profesionales" (GitHub, LinkedIn, Portafolio)<br>• Sección "CV" (nombre de archivo, tamaño)<br>• Iconos de edición en cada sección (lápiz) |
| **Acciones** | 1. Hacer clic en lápiz de "Datos Personales" para editar (Pantalla 12)<br>2. Hacer clic en lápiz de "Enlaces" para editar (Pantalla 13)<br>3. Hacer clic en lápiz de "Habilidades" para editar (Pantalla 14)<br>4. Hacer clic en CV para descargar o previsualizar<br>5. Hacer clic en enlaces para abrir en navegador |
| **Validaciones** | • El porcentaje de perfil se calcula con campos completados<br>• Los enlaces deben ser URLs válidas |
| **Feedback** | • Al completar más secciones, el porcentaje aumenta |
| **Destino** | • Edición → Pantallas 12, 13, 14 según corresponda |

---

### PANTALLA 12: EDITAR DATOS PERSONALES (CON MAPA)
**Nombre en archivo:** `image.png` (duodécima)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Modificar información personal y ubicación |
| **Componentes** | • Campos editables: DNI, fecha nacimiento, email, teléfono, dirección<br>• Botón "Usar mi ubicación actual" para geolocalización<br>• Mapa interactivo con pin arrastrable<br>• Instrucción: "Mantén presionado y arrastra el pin para ajustar tu residencia"<br>• Botón "Guardar Cambios" |
| **Acciones** | 1. Modificar campos necesarios<br>2. Opcional: hacer clic en "Usar mi ubicación actual" para centrar mapa<br>3. Arrastrar pin para ajustar coordenadas<br>4. Hacer clic en "Guardar Cambios" |
| **Validaciones** | • Los campos deben cumplir mismos criterios que en registro<br>• Las coordenadas deben ser válidas (lat, lon)<br>• Si no se modifica ubicación, mantener la anterior |
| **Feedback** | • Mensaje de éxito al guardar<br>• Si hay errores, mostrar en campos correspondientes |
| **Destino** | • Éxito: Vuelve a Pantalla 11 con datos actualizados |

---

### PANTALLA 13: EDITAR ENLACES PROFESIONALES
**Nombre en archivo:** `image.png` (decimotercera)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Actualizar enlaces a redes profesionales y portafolio |
| **Componentes** | • Campo "GitHub" (URL)<br>• Campo "LinkedIn" (URL)<br>• Campo "Portafolio / Web" (URL)<br>• Botón "Actualizar Enlaces" |
| **Acciones** | 1. Modificar los enlaces<br>2. Hacer clic en "Actualizar Enlaces" |
| **Validaciones** | • Las URLs deben tener formato válido (https://...)<br>• Se permite dejar campos vacíos |
| **Feedback** | • Mensaje de éxito al guardar |
| **Destino** | • Éxito: Vuelve a Pantalla 11 con enlaces actualizados |

---

### PANTALLA 14: GESTIONAR HABILIDADES
**Nombre en archivo:** `image.png` (decimocuarta)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Actualizar las habilidades del postulante |
| **Componentes** | • Buscador "Buscar habilidades y competencias..."<br>• Lista de habilidades con checkboxes<br>• Botón "Guardar cambios" |
| **Acciones** | 1. Buscar habilidades por texto<br>2. Marcar/desmarcar checkboxes para seleccionar habilidades<br>3. Hacer clic en "Guardar cambios" |
| **Validaciones** | • No hay límite mínimo de habilidades (pero se recomienda al menos 3)<br>• Las selecciones se guardan en el perfil |
| **Feedback** | • Mensaje de éxito al guardar |
| **Destino** | • Éxito: Vuelve a Pantalla 11 con habilidades actualizadas |
| **Mejora necesaria** | • Esta pantalla debería separar Hard Skills y Soft Skills, e incluir idiomas con niveles. Sugiero rediseñarla con pestañas o secciones diferenciadas. |

---

## RESUMEN DEL FLUJO COMPLETO (14 PANTALLAS)

```
[1] Inicio Sesión
    │
    ▼
[2] Selección de Rol
    │
    ▼ (Postulante)
[3] Registro Paso 1 (Cuenta)
    │
    ▼
[4] Registro Paso 2 (Datos Personales + Ubicación)
    │
    ▼
[5] Registro Paso 3 (Habilidades + CV)
    │
    ▼
[6] Dashboard Principal
    ├────────────────┬────────────────┬────────────────┐
    ▼                ▼                ▼                ▼
[7] Notificaciones [8] Mis Postulaciones [9] Ofertas Guardadas [10] Calendario Ferias
    │                                   │
    ▼                                   ▼
[11] Mi Perfil                    [Detalle de Oferta]*
    ├────────────┬────────────┐         (pantallas pendientes)
    ▼            ▼            ▼
[12] Editar    [13] Editar   [14] Gestionar
     Datos       Enlaces      Habilidades
   Personales
```

*Nota: Faltan las pantallas de **Detalle de Oferta**, **Aplicación a Oferta**, y las correspondientes al flujo de **Empresa** y **Administración**.

---
Aquí tienes el análisis detallado de las nuevas pantallas del postulante, integradas al flujo completo. He mantenido el mismo formato de tabla para cada pantalla, agregando observaciones y conectándolas con las anteriores.

---

## PANTALLA 15: MAPA DE OFERTAS (EXPLORACIÓN GEOGRÁFICA)
**Archivo:** `image.png` (primera - Madrid)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Visualizar ofertas en un mapa interactivo y lista lateral para exploración geográfica |
| **Componentes** | • Mapa con calles y puntos de referencia (fondo)<br>• Lista lateral de ofertas (superpuesta o panel deslizante)<br>• Cada oferta en lista: título, empresa, distancia, rango salarial<br>• Barra de búsqueda superior (no visible aquí, pero se infiere) |
| **Acciones** | 1. Desplazar mapa para ver nuevas zonas (actualiza lista)<br>2. Hacer clic en una oferta de la lista para ver detalle<br>3. Posiblemente hacer clic en pin del mapa para ver minitarjeta |
| **Validaciones** | • Las ofertas se cargan según el viewport del mapa y filtros aplicados<br>• Distancia calculada desde ubicación del candidato (perfil o actual) |
| **Feedback** | • Clustering de pines si hay muchas ofertas<br>• La lista se ordena por proximidad o match |
| **Conexiones** | • Al hacer clic en una oferta → Pantalla 17 (Detalle de oferta)<br>• Desde barra inferior se puede acceder a otras secciones |
| **Observaciones** | • El mapa usa puntos de referencia (Estadio, Universidad) que ayudan a orientarse<br>• La lista muestra 4 ofertas con distancias (0.8 km, 2.5 km, etc.)<br>• El diseño parece ser de tipo "split screen" con mapa y lista. En móvil, podría ser un panel deslizante desde abajo |

---

## PANTALLA 16: FILTROS AVANZADOS
**Archivo:** `image.png` (segunda - Configuración de Búsqueda)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Refinar la búsqueda de ofertas con filtros específicos |
| **Componentes** | • Título "Configuración de Búsqueda" con botón "Restablecer"<br>• Slider de radio de distancia (1-20 km)<br>• Campos de remuneración mínima y máxima (USD)<br>• Dropdown de nivel educativo (Cualquier nivel, etc.)<br>• Checkboxes de modalidad (Presencial, Remoto, Híbrido)<br>• Opciones de fecha de publicación (Cualquier fecha, Última semana, Últimos días)<br>• Botones "Limpiar todo" y "Aplicar filtros" |
| **Acciones** | 1. Ajustar slider de distancia<br>2. Ingresar valores de salario<br>3. Seleccionar nivel educativo<br>4. Marcar/desmarcar modalidades<br>5. Elegir fecha de publicación<br>6. Aplicar o limpiar |
| **Validaciones** | • Salario mínimo ≤ salario máximo<br>• Radio de distancia entre 1 y 20 km (o configurable)<br>• Al menos una modalidad seleccionada (por defecto todas) |
| **Feedback** | • Al aplicar, se cierra modal y se actualizan mapa y lista (Pantalla 15) |
| **Conexiones** | • "Aplicar filtros" → Pantalla 15 actualizada |
| **Observaciones** | • El slider muestra "1 km" y "20 km" con un rango visual<br>• La moneda está en USD, pero podría ser configurable a moneda local (Soles en Perú)<br>• "Nivel educativo" como dropdown simplifica, pero podría necesitar múltiple selección (mínimo requerido)<br>• Los checkboxes de modalidad funcionan bien |

---

## PANTALLA 17: DETALLE DE OFERTA (VISTA CANDIDATO)
**Archivo:** `image.png` (tercera - Detalle de la Vacante)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Mostrar información completa de una oferta y permitir postulación |
| **Componentes** | • Título y empresa con número de reseñas<br>• Sección "Ubicación y Trayecto" con mapa esquemático y puntos de referencia<br>• Condiciones: salario, modalidad, contrato<br>• Descripción del puesto (funciones)<br>• Requisitos (lista)<br>• Botón "Postular" (no visible aquí, pero se infiere en la parte inferior) |
| **Acciones** | 1. Leer detalles<br>2. Hacer clic en "Postular" para ir a confirmación (Pantalla 18)<br>3. Posiblemente guardar oferta (corazón) |
| **Validaciones** | • Si ya postuló, el botón cambia a "Ya postulaste"<br>• Si la oferta expiró, deshabilitado |
| **Feedback** | • Indicador de match (no visible aquí, pero en flujo original se menciona) |
| **Conexiones** | • "Postular" → Pantalla 18<br>• Al hacer clic en el nombre de la empresa → Pantalla 20 (Perfil de empresa) |
| **Observaciones** | • El mapa esquemático muestra puntos de referencia pero no una ruta real. Podría ser un mapa estático con la ubicación de la empresa y un círculo de distancia<br>• Los requisitos están en lista, bien<br>• "Jornada Tiempo completo" está en la sección de ubicación, debería estar en condiciones<br>• Faltan: badge de verificación de empresa, rating, y porcentaje de match (como en flujo original) |

---

## PANTALLA 18: CONFIRMACIÓN DE POSTULACIÓN
**Archivo:** `image.png` (cuarta - Confirmar Postulación)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Validar que el candidato cumple requisitos y confirmar envío |
| **Componentes** | • Checklist de requisitos: Perfil completo >80%, CV actualizado, Cumple distancia<br>• Información de CV: nombre de archivo y botón "Cambiar"<br>• Teléfono de contacto (editable)<br>• Botón "Confirmar y Enviar Postulación" |
| **Acciones** | 1. Verificar que los check estén verdes (cumplidos)<br>2. Opcional: cambiar CV o teléfono<br>3. Confirmar envío |
| **Validaciones** | • Si algún requisito no se cumple, el botón de confirmar está deshabilitado<br>• Teléfono debe ser válido (formato) |
| **Feedback** | • Al confirmar, redirige a pantalla de éxito |
| **Conexiones** | • "Confirmar" → Pantalla 19<br>• "Cambiar" (CV) → Abre selector de archivos para subir nuevo PDF |
| **Observaciones** | • Excelente uso de checklist visual. Da confianza al usuario<br>• El teléfono se puede editar por si quiere usar otro para esta oferta<br>• Muy claro y directo |

---

## PANTALLA 19: POSTULACIÓN EXITOSA
**Archivo:** `image.png` (quinta - "Postulación : Jucocessyión" - debe ser "Postulación Exitosa")

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Confirmar que la postulación se envió correctamente |
| **Componentes** | • Icono de éxito (check o similar)<br>• Mensaje: "¡Tu postulación está en camino! La empresa ha sido notificada..."<br>• Botón "Volver al Mapa de Empleos" |
| **Acciones** | 1. Hacer clic en botón para volver a exploración |
| **Conexiones** | • "Volver al Mapa de Empleos" → Pantalla 15 |
| **Observaciones** | • Pantalla simple y efectiva<br>• Podría incluir un enlace a "Mis Postulaciones" para ver el estado<br>• El texto "Jucocessyión" es un error tipográfico, debe ser "Postulación Exitosa" |

---

## PANTALLA 20: PERFIL DE EMPRESA (VISTA CANDIDATO)
**Archivo:** `image.png` (sexta - TechSoluciones S.A.)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Mostrar información de la empresa a los candidatos |
| **Componentes** | • Nombre, industria, botones "Seguir" y "Sitio Web"<br>• Pestañas: Información, Reseñas, Empleos<br>• Datos clave: tamaño, sede, rating<br>• Descripción "Sobre nosotros"<br>• Industria, año de fundación, especialidades<br>• Ubicación principal y enlace "Ver en el mapa" |
| **Acciones** | 1. Seguir a la empresa (toggle)<br>2. Ir al sitio web (abre navegador)<br>3. Cambiar entre pestañas (Información por defecto)<br>4. Ver ubicación en mapa |
| **Validaciones** | • Los datos vienen de BD de empresa<br>• "Seguir" guarda en preferencias del candidato |
| **Conexiones** | • "Ver en el mapa" → abre Google Maps con esa dirección<br>• Pestaña "Empleos" → Pantalla 22<br>• Pestaña "Reseñas" → Pantalla 21 |
| **Observaciones** | • Diseño claro y profesional<br>• El rating (4.8 con 1.2k reseñas) es visible<br>• Buen detalle de especialidades (Cloud, AI, Mobile) |

---

## PANTALLA 21: PERFIL DE EMPRESA - RESEÑAS (REPUTACIÓN)
**Archivo:** `image.png` (séptima - PERFIL DE EMPRESA con desglose)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Mostrar calificaciones detalladas de la empresa |
| **Componentes** | • Calificación general (4.8/5) con estrellas y número de evaluaciones<br>• Botón "★ Calificar Empresa"<br>• Desglose de reputación en tabla: Salario, Ambiente, Trato, con puntuación y descripción<br>• Barra de navegación inferior (Empresas, Guardados, Perfil) |
| **Acciones** | 1. Hacer clic en "Calificar Empresa" → Pantalla 23<br>2. Ver desglose |
| **Validaciones** | • Las reseñas son anónimas según el sistema<br>• Solo candidatos que han interactuado pueden calificar (opcional) |
| **Conexiones** | • "Calificar Empresa" → Pantalla 23 |
| **Observaciones** | • El desglose con valores numéricos y descripciones es muy útil<br>• Incluye "Ambiente laboral" y "Trato de jefatura", cubriendo aspectos clave |

---

## PANTALLA 22: PERFIL DE EMPRESA - EMPLEOS (VACANTES ACTIVAS)
**Archivo:** `image.png` (octava - TECHSOLUCIONES S.A. con lista)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Listar todas las vacantes activas de la empresa |
| **Componentes** | • Pestañas (Información, Reseñas, Empleos) activa en Empleos<br>• Lista de vacantes con:<br>  - Etiqueta de modalidad (REMOTO, HÍBRIDO, PRESENCIAL)<br>  - Etiqueta "URGENTE" si aplica<br>  - Título del puesto<br>  - Rango salarial (en Soles)<br>  - Tiempo de publicación ("Hace 2 horas")<br>  - Botón "Postular"<br>• Indicador de carga ("Cargando más vacantes...") |
| **Acciones** | 1. Hacer clic en "Postular" de una oferta → Pantalla 17 (detalle de esa oferta)<br>2. Scroll infinito para más vacantes |
| **Validaciones** | • Las vacantes se ordenan por fecha (más recientes primero) |
| **Conexiones** | • "Postular" → Pantalla 17 (detalle) |
| **Observaciones** | • Buen uso de etiquetas de modalidad y urgencia<br>• Salarios en Soles (moneda local), correcto para Perú<br>• Tiempo de publicación relativo ("hace 2 horas") es claro |

---

## PANTALLA 23: CALIFICAR EMPRESA
**Archivo:** `image.png` (novena - Calificar a TechSoluciones)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Permitir al candidato calificar a la empresa anónimamente |
| **Componentes** | • Título "Calificar a TechSoluciones"<br>• Tres categorías con estrellas: Salario, Ambiente, Trato<br>• Nota aclaratoria: "Tu calificación será totalmente anónima y ayudará a otros postulantes."<br>• Botón "Enviar Calificación" |
| **Acciones** | 1. Seleccionar número de estrellas para cada categoría (1-5)<br>2. Enviar |
| **Validaciones** | • Todas las categorías deben tener una calificación (por defecto quizá 0, pero se debe obligar a seleccionar)<br>• Solo se puede calificar una vez por usuario (o una por interacción) |
| **Feedback** | • Mensaje de éxito al enviar<br>• Cierra la pantalla y vuelve a reseñas |
| **Conexiones** | • Éxito → Pantalla 21 actualizada con nueva calificación |
| **Observaciones** | • Simple y efectivo<br>• El anonimato es importante y se indica<br>• Se podría añadir un campo de comentario opcional para texto, pero no está |

---

## FLUJO COMPLETO DEL POSTULANTE (ACTUALIZADO)

Aquí tienes el mapa de navegación completo con todas las pantallas identificadas (numeradas en orden lógico):

```
[1] Login
    |
    v
[2] Selección Rol
    |
    v (Postulante)
[3] Registro Paso 1 (Cuenta)
    |
    v
[4] Registro Paso 2 (Datos Personales)
    |
    v
[5] Registro Paso 3 (Habilidades + CV)
    |
    v
[6] Dashboard
    |---|---|--------------------------------|-----------------|
    v   v   v                                v                 v
[7] Notificaciones  [8] Mis Postulaciones  [9] Ofertas Guardadas  [10] Calendario Ferias  [11] Mi Perfil
    |               |                       |                       |                       |
    v               v                       v                       v                       v
[17] Detalle      [8a] Detalle Postulac.   [17] Detalle Oferta    [10a] Detalle Evento   [12] Editar Datos
 Oferta (desde     (no mostrada, sería      (desde guardadas)      (no mostrada)          [13] Editar Enlaces
 notificación)      similar a [17])                                                    [14] Gestionar Habilidades
    |
    v
[18] Confirmar Postulación
    |
    v
[19] Postulación Exitosa
    |
    v (Volver)
[15] Mapa de Empleos (exploración)
    |
    |-[16] Filtros
    |
    v (clic oferta)
[17] Detalle Oferta
    |
    v
[18] Confirmar...
    |
    v
[19] Éxito
    |
    v (clic empresa en oferta)
[20] Perfil Empresa
    |
    |-[21] Reseñas
    |   |
    |   v
    | [23] Calificar Empresa
    |
    |-[22] Empleos de Empresa (lista de vacantes)
        |
        v (clic oferta)
        [17] Detalle Oferta (de esa empresa)
```

**Notas:**
- Las pantallas [8a] y [10a] no están diseñadas pero se infieren: detalle de postulación individual y detalle de evento.
- Desde [11] Mi Perfil se accede a las ediciones ([12], [13], [14]).
- La barra de navegación inferior conecta [6], [15], [10], [11] y quizá [9] (Guardados) o [20] (Empresas seguidas).

---

## RECOMENDACIONES FINALES PARA LAS PANTALLAS DEL POSTULANTE

1. **Completitud del perfil**: Asegurar que en [5] Registro Paso 3 se incluya también la opción de agregar formación y experiencia (aunque sea después). El perfil debe poder llegar al 100% con esas secciones.
2. **Match en exploración**: En [15] Mapa y [17] Detalle, mostrar el porcentaje de match para ayudar al candidato a priorizar.
3. **Verificación de empresa**: Incluir badge de "verificada" en [17] y [20].
4. **Modo offline**: En [9] Ofertas Guardadas, ya se maneja bien. Asegurar que las ofertas guardadas offline también muestren el detalle completo sin conexión.
5. **Notificaciones**: En [7], las notificaciones de proximidad deberían basarse en el último algoritmo de matching.
6. **Calificaciones**: En [23], considerar agregar un campo de comentario para reseñas textuales, enriqueciendo la reputación.

---

Aquí tienes el análisis detallado de las **6 nuevas pantallas del flujo de la empresa**, siguiendo el mismo formato que usamos para el postulante. Cada pantalla incluye propósito, componentes, acciones, validaciones y conexiones con otras pantallas. Al final, presento el flujo completo integrado.

---

## PANTALLA 24: DASHBOARD DE EMPRESA (PANEL DE CONTROL)
**Archivo:** `image.png` (primera - Hola, Logística S.A.)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Mostrar métricas clave y actividades recientes de la empresa |
| **Componentes** | • Saludo personalizado "Hola, Logística S.A."<br>• Indicador de estado SUNAT: "ACTIVO" con badge verde<br>• Tarjetas de métricas: OFERTAS (5), REVISIÓN (12), ENTREVISTAS (3)<br>• Sección "Próximas Entrevistas" con lista y enlace "VER AGENDA"<br>• Cada entrevista: nombre candidato, fecha/hora, puesto, tipo (📌 Videollamada / 📍 Sede Central)<br>• Sección "Ofertas Recientes" con: título, tiempo publicación, número de postulantes, botón "[Ver candidatos]"<br>• Barra de navegación inferior: Inicio, Ofertas, Postulantes, Ajustes |
| **Acciones** | 1. Hacer clic en "VER AGENDA" → vista de calendario completo (pantalla no mostrada)<br>2. Hacer clic en una entrevista → ver detalle de esa cita<br>3. Hacer clic en "[Ver candidatos]" de una oferta → Pantalla 26 (Gestión de Postulantes) filtrada por esa oferta<br>4. Navegación inferior a otras secciones |
| **Validaciones** | • Estado SUNAT debe ser ACTIVO para operar normalmente. Si cambia a inactivo, mostrar alerta y restringir acciones |
| **Feedback** | • Los badges de estado SUNAT ayudan a la confianza<br>• Las ofertas recientes muestran contador de postulantes |
| **Conexiones** | • "[Ver candidatos]" → Pantalla 26<br>• "VER AGENDA" → pantalla de agenda (no mostrada)<br>• "Ofertas" en barra → Pantalla 25<br>• "Postulantes" en barra → Pantalla 26 (todos los postulantes) |
| **Observaciones** | • Diseño claro y funcional. Las métricas dan una vista rápida del estado<br>• Las entrevistas muestran íconos que diferencian virtual/presencial, muy útil<br>• En ofertas recientes, sería bueno ver también el estado de cada oferta (activa, pausada, etc.) |

---

## PANTALLA 25: MIS PUBLICACIONES ACTIVAS
**Archivo:** `image.png` (segunda - Mis Publicaciones Activas)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Gestionar todas las ofertas publicadas por la empresa |
| **Componentes** | • Título "Mis Publicaciones Activas" con subtítulo "PANEL DE EMPRESA"<br>• Pestañas: "Activas (12)", "Finalizadas", "Borradores" (la imagen muestra "Finalizadas" y "Borradores" como enlaces separados)<br>• Lista de ofertas con:<br>  - Badge de estado (ACTIVA, FINALIZADA)<br>  - Título del puesto<br>  - Tiempo de publicación ("Publicado hace 2 días")<br>  - Para activas: enlaces "[Proyecto]" (editar) y "[Recibidos]" (ver postulantes)<br>  - Para finalizadas: contador de recibidos (ej. "89 RECIBIDOS")<br>• Barra de navegación inferior: Inicio, Ofertas, Métricas, Ajustes |
| **Acciones** | 1. Cambiar entre pestañas para filtrar ofertas<br>2. En ofertas activas: hacer clic en "[Proyecto]" para editar la oferta (Pantalla 9 del flujo original)<br>3. En ofertas activas: hacer clic en "[Recibidos]" para ver postulantes (Pantalla 26)<br>4. En ofertas finalizadas: ver contador (no hay acción, solo informativo)<br>5. Navegación inferior |
| **Validaciones** | • Las ofertas en borrador no son visibles para candidatos<br>• Las finalizadas no permiten nuevas postulaciones |
| **Feedback** | • Los badges de color ayudan a distinguir estados<br>• Los enlaces "[Recibidos]" son llamativos a la acción |
| **Conexiones** | • "[Recibidos]" → Pantalla 26 (filtrada por esa oferta)<br>• "[Proyecto]" → Pantalla de edición de oferta (similar a Pantalla 9 pero precargada) |
| **Observaciones** | • La interfaz es limpia y permite gestionar múltiples ofertas fácilmente<br>• En ofertas finalizadas, sería útil poder ver los postulantes seleccionados o contratados<br>• El nombre "Proyecto" como enlace puede confundir; sería mejor "Editar" o "Ver oferta" |

---

## PANTALLA 26: GESTIÓN DE POSTULANTES (LISTA)
**Archivo:** `image.png` (tercera - Gestión de Postulantes)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Visualizar y filtrar postulantes a una oferta específica o a todas |
| **Componentes** | • Título "Gestión de Postulantes" con subtítulo "REFINAMIENTO DE ESTADOS"<br>• Contador total "Todos 24" y pestañas: "Nuevos", "En revisión", "Entrevistas" (la imagen muestra "Nuevos" y "En revisión" seleccionables, y "Entrevistas" como pestaña)<br>• Lista de postulantes con tarjetas que incluyen:<br>  - Nombre del candidato<br>  - Distancia y distrito (ej. "A 3.2km en Miraflores")<br>  - Porcentaje de match (ej. "Match 95%") con color según rango<br>  - Para algunos, etiqueta de estado (ej. "Seleccionado", "Rechazado") con fecha de modificación<br>• No se ve barra inferior en esta captura, pero probablemente sí |
| **Acciones** | 1. Hacer clic en una pestaña para filtrar por estado<br>2. Hacer clic en un postulante para ver su perfil detallado (Pantalla 28)<br>3. Posiblemente acciones rápidas (no visibles aquí) |
| **Validaciones** | • Los matches se calculan con algoritmo de matching<br>• Los estados se actualizan según acciones del reclutador |
| **Feedback** | • Los porcentajes de match usan colores (verde >70%, ámbar 40-70%, rojo <40%)<br>• La distancia ayuda a priorizar candidatos locales |
| **Conexiones** | • Clic en postulante → Pantalla 28 (Perfil del candidato desde empresa)<br>• Las pestañas cambian la lista dinámicamente |
| **Observaciones** | • La palabra "REFINAMIENTO" es un error, debe ser "GESTIÓN" o "ADMINISTRACIÓN"<br>• En la lista se mezclan candidatos con estados (Seleccionado, Rechazado) con otros sin estado. Podría tener un indicador visual más claro<br>• Falta un botón de filtros avanzados (por match, distancia, etc.) |

---

## PANTALLA 27: GESTIÓN DE POSTULANTES - CAMBIO DE ESTADO (MODAL)
**Archivo:** `image.png` (cuarta - Gestión de Postulantes con modal)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Cambiar el estado de un postulante específico |
| **Componentes** | • Título "Gestión de Postulantes" con subtítulo "REFERÁNDOTE DE ESTADOS" (error tipográfico)<br>• Indicador del candidato seleccionado (Juan Pérez, con ubicación)<br>• Lista de opciones de estado (radio buttons o similar):<br>  - Enviado<br>  - En revisión<br>  - Entrevista<br>  - Seleccionado<br>  - Rechazado<br>• Botón "Confirmar cambio" |
| **Acciones** | 1. Seleccionar un nuevo estado<br>2. Hacer clic en "Confirmar cambio"<br>3. El modal se cierra y la lista se actualiza |
| **Validaciones** | • No se puede volver a un estado anterior si ya pasó (ej. de "Seleccionado" no se puede bajar a "En revisión")<br>• Al cambiar, se registra la fecha de modificación |
| **Feedback** | • Notificación de éxito al cambiar<br>• La lista refleja el nuevo estado y la fecha actualizada |
| **Conexiones** | • Al confirmar, cierra modal y actualiza Pantalla 26 |
| **Observaciones** | • "REFERÁNDOTE" es un error, debe ser "CAMBIO DE ESTADO"<br>• Los estados cubren el ciclo típico de reclutamiento<br>• Sería bueno permitir agregar notas o feedback al cambiar a "Rechazado" (para que el candidato sepa el motivo) |

---

## PANTALLA 28: PERFIL DEL CANDIDATO (VISTA EMPRESA)
**Archivo:** `image.png` (quinta - Perfil del Candidato)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Mostrar información detallada de un candidato a la empresa |
| **Componentes** | • Indicador de match: "95% MATCH" grande<br>• Puesto al que aplica: "Senior UI Designer"<br>• Distancia a la sede: "📧 A 3.2km de tu sede" (el ícono de sobre es raro, debería ser 📍)<br>• Datos de contacto: teléfono y correo<br>• Resumen profesional (descripción)<br>• Habilidades (solo muestra "Liderazgo" y "Scrum", parece incompleto)<br>• Botones: "[Descargar CV]" y "[Contactar]"<br>• Barra de navegación inferior: Inicio, Ofertas, Métricas, Ajustes |
| **Acciones** | 1. Descargar CV (PDF)<br>2. Hacer clic en "Contactar" → abre chat o modal de contacto (no mostrado)<br>3. Navegación inferior |
| **Validaciones** | • Los datos vienen del perfil del candidato<br>• Si el candidato no tiene CV, el botón está deshabilitado |
| **Feedback** | • El match grande da confianza al reclutador |
| **Conexiones** | • "Contactar" → abre chat o formulario de contacto (pantalla no mostrada)<br>• "Descargar CV" → descarga archivo |
| **Observaciones** | • El resumen profesional está bien, pero las habilidades están incompletas en el ejemplo<br>• El ícono de 📧 para distancia no es adecuado; usar 📍<br>• Faltan secciones: formación académica, experiencia laboral, idiomas (que deberían venir del perfil del candidato)<br>• Sería útil ver también el progreso del candidato en el proceso (estado actual) |

---

## PANTALLA 29: PERFIL CORPORATIVO (CONFIGURACIÓN DE EMPRESA)
**Archivo:** `image.png` (sexta - Perfil Corporativo)

| Aspecto | Descripción |
|---------|-------------|
| **Propósito** | Mostrar y editar la información pública de la empresa |
| **Componentes** | • Título "Perfil Corporativo"<br>• Nombre de empresa: "Razón Social S.A.C." con badge "Verificado por SUNAT" y RUC<br>• Reputación: 4.8 estrellas y "124 reseñas" (enlace a reseñas)<br>• Sección "Información General":<br>  - Sobre nosotros (descripción)<br>  - Industria: Tecnología<br>  - Tamaño: Mediana (51-250 emp.)<br>• Ubicación Sede: dirección y coordenadas<br>• Datos de Contacto: teléfono, correo, sitio web |
| **Acciones** | 1. Hacer clic en "124 reseñas" → ver reseñas de candidatos (Pantalla 21 de postulante)<br>2. Posiblemente editar perfil (no visible, pero se infiere un botón de edición)<br>3. Hacer clic en sitio web para abrir navegador |
| **Validaciones** | • Los datos deben estar completos para que la empresa sea visible<br>• La verificación SUNAT debe actualizarse periódicamente |
| **Feedback** | • El badge de verificado da confianza a los candidatos |
| **Conexiones** | • "124 reseñas" → Pantalla 21 (vista de reseñas, igual para candidatos) |
| **Observaciones** | • Esta pantalla es prácticamente la misma que la Pantalla 20 del postulante, pero con foco en edición/configuración<br>• Sería útil agregar botones para editar cada sección (lápiz)<br>• Las coordenadas se muestran, lo que ayuda a geolocalización<br>• La reputación se basa en reseñas de candidatos, coherente con el sistema |

---

## FLUJO COMPLETO DE LA EMPRESA

```
[24] Dashboard Empresa
    |
    |-- "VER AGENDA" --> [Agenda] (no mostrada)
    |-- "[Ver candidatos]" (en oferta reciente) --> [26] Gestión Postulantes (filtrado)
    |-- Barra "Ofertas" --> [25] Mis Publicaciones
    |-- Barra "Postulantes" --> [26] Gestión Postulantes (todos)
    |
    v
[25] Mis Publicaciones
    |
    |-- "[Recibidos]" (en oferta) --> [26] Gestión Postulantes (filtrado)
    |-- "[Proyecto]" (en oferta) --> [Editar Oferta] (similar a P9)
    |
    v
[26] Gestión Postulantes (lista)
    |
    |-- Clic en postulante --> [28] Perfil del Candidato
    |-- Clic en "Cambiar estado" (desde acción rápida) --> [27] Modal Cambio Estado
    |
    v
[28] Perfil del Candidato
    |
    |-- "Contactar" --> [Chat/Contacto] (no mostrado)
    |-- "Descargar CV" --> descarga PDF
    |
[27] Modal Cambio Estado
    |
    |-- Confirmar --> actualiza [26]
    |
[29] Perfil Corporativo
    |
    |-- "124 reseñas" --> [21] Reseñas (vista pública)
    |-- Editar (si se implementa) --> formularios de edición
```

---

## INTEGRACIÓN CON EL FLUJO DEL POSTULANTE

| Pantalla Empresa | Se conecta con Pantalla Postulante |
|------------------|-------------------------------------|
| 24 Dashboard | No directo |
| 25 Mis Publicaciones | Las ofertas vistas aquí son las mismas que ven los postulantes en exploración |
| 26 Gestión Postulantes | Los perfiles mostrados aquí son los de postulantes registrados |
| 27 Cambio estado | Al cambiar estado, se genera notificación al postulante (Pantalla 7) |
| 28 Perfil Candidato | Misma información que el postulante ve en su propio perfil (Pantalla 11), pero con match visible |
| 29 Perfil Corporativo | Misma información que el postulante ve en Pantalla 20 (Perfil de Empresa) |

---

## RESUMEN DE PANTALLAS IDENTIFICADAS HASTA AHORA

| # | Nombre | Tipo |
|---|--------|------|
| 1 | Inicio Sesión | Postulante/Empresa |
| 2 | Selección de Rol | Postulante/Empresa |
| 3 | Registro Postulante Paso 1 | Postulante |
| 4 | Registro Postulante Paso 2 | Postulante |
| 5 | Registro Postulante Paso 3 | Postulante |
| 6 | Dashboard Postulante | Postulante |
| 7 | Notificaciones | Postulante |
| 8 | Mis Postulaciones | Postulante |
| 9 | Ofertas Guardadas | Postulante |
| 10 | Calendario Ferias | Postulante |
| 11 | Mi Perfil | Postulante |
| 12 | Editar Datos Personales | Postulante |
| 13 | Editar Enlaces | Postulante |
| 14 | Gestionar Habilidades | Postulante |
| 15 | Mapa de Empleos | Postulante |
| 16 | Filtros Avanzados | Postulante |
| 17 | Detalle de Oferta | Postulante |
| 18 | Confirmar Postulación | Postulante |
| 19 | Postulación Exitosa | Postulante |
| 20 | Perfil de Empresa (Info) | Postulante/Empresa |
| 21 | Perfil de Empresa (Reseñas) | Postulante/Empresa |
| 22 | Perfil de Empresa (Empleos) | Postulante/Empresa |
| 23 | Calificar Empresa | Postulante |
| 24 | Dashboard Empresa | Empresa |
| 25 | Mis Publicaciones Activas | Empresa |
| 26 | Gestión de Postulantes (lista) | Empresa |
| 27 | Gestión de Postulantes (cambio estado) | Empresa |
| 28 | Perfil del Candidato (vista empresa) | Empresa |
| 29 | Perfil Corporativo | Empresa |

---

## OBSERVACIONES GENERALES DEL FLUJO EMPRESA

1. **Coherencia con postulante**: Las pantallas de perfil de empresa (20-22) y perfil corporativo (29) son consistentes, lo que facilita el desarrollo.
2. **Gestión de estados**: El modal de cambio de estado (27) es simple pero efectivo. Sería bueno permitir agregar feedback al rechazar.
3. **Métricas**: El dashboard (24) ofrece métricas útiles, pero podrían incluirse gráficos de tendencias (postulaciones por día, etc.).
4. **Búsqueda de candidatos**: En la lista de postulantes (26), faltan filtros avanzados por match, distancia, habilidades. Sería un complemento valioso.
5. **Notificaciones a candidatos**: Cuando la empresa cambia un estado, debe generarse automáticamente una notificación al candidato (Pantalla 7).
6. **Verificación SUNAT**: El badge en dashboard y perfil es clave para la confianza. Asegurar actualización periódica.

---
