package pe.edu.appempleoslocal.Utils;

import java.util.regex.Pattern;

/**
 * Clase utilitaria para validaciones de datos.
 * Contiene métodos estáticos para validar inputs del usuario.
 */
public class Validadores {

    // Patrones regex
    private static final Pattern PATRON_EMAIL = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@(.+)$"
    );

    private static final Pattern PATRON_DNI = Pattern.compile(
            "^[0-9]{8}$"
    );

    private static final Pattern PATRON_TELEFONO = Pattern.compile(
            "^[0-9]{9}$"
    );

    private static final Pattern PATRON_FECHA = Pattern.compile(
            "^\\d{4}-\\d{2}-\\d{2}$"
    );

    private static final Pattern PATRON_RUC = Pattern.compile(
            "^[0-9]{11}$"
    );

    // Constructor privado para evitar instanciación
    private Validadores() {
        throw new AssertionError("No se puede instanciar la clase Validadores");
    }

    // ==================== VALIDACIONES ====================

    /**
     * Valida que el email tenga un formato válido.
     *
     * @param email Email a validar
     * @return true si es válido, false en caso contrario
     */
    public static boolean esEmailValido(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return PATRON_EMAIL.matcher(email.trim()).matches();
    }

    /**
     * Valida que el DNI tenga exactamente 8 dígitos.
     *
     * @param dni DNI a validar
     * @return true si es válido, false en caso contrario
     */
    public static boolean esDNIValido(String dni) {
        if (dni == null || dni.trim().isEmpty()) {
            return false;
        }
        return PATRON_DNI.matcher(dni.trim()).matches();
    }

    /**
     * Valida que el teléfono tenga exactamente 9 dígitos.
     * Válido para Perú.
     *
     * @param telefono Teléfono a validar
     * @return true si es válido, false en caso contrario
     */
    public static boolean esTelefonoValido(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            return false;
        }
        return PATRON_TELEFONO.matcher(telefono.trim()).matches();
    }

    /**
     * Valida que el RUC tenga exactamente 11 dígitos.
     * Válido para Perú.
     *
     * @param ruc RUC a validar
     * @return true si es válido, false en caso contrario
     */
    public static boolean esRUCValido(String ruc) {
        if (ruc == null || ruc.trim().isEmpty()) {
            return false;
        }
        return PATRON_RUC.matcher(ruc.trim()).matches();
    }

    /**
     * Valida que la contraseña sea segura.
     * Requisitos:
     * - Mínimo 8 caracteres
     * - Al menos una mayúscula
     * - Al menos un número
     * - Opcionalmente: caracteres especiales
     *
     * @param contrasena Contraseña a validar
     * @return true si es segura, false en caso contrario
     */
    public static boolean esContraseniaSegura(String contrasena) {
        if (contrasena == null || contrasena.length() < 8) {
            return false;
        }

        // Verificar que tenga al menos una mayúscula
        if (!contrasena.matches(".*[A-Z].*")) {
            return false;
        }

        // Verificar que tenga al menos un número
        if (!contrasena.matches(".*[0-9].*")) {
            return false;
        }

        return true;
    }

    /**
     * Valida que la fecha tenga el formato yyyy-MM-dd.
     *
     * @param fecha Fecha a validar
     * @return true si el formato es válido, false en caso contrario
     */
    public static boolean esFechaValida(String fecha) {
        if (fecha == null || fecha.trim().isEmpty()) {
            return false;
        }

        // Validar formato
        if (!PATRON_FECHA.matcher(fecha.trim()).matches()) {
            return false;
        }

        // Validar que sea una fecha real
        try {
            String[] partes = fecha.split("-");
            int anio = Integer.parseInt(partes[0]);
            int mes = Integer.parseInt(partes[1]);
            int dia = Integer.parseInt(partes[2]);

            if (mes < 1 || mes > 12) {
                return false;
            }

            int diasMaximos = obtenerDiasDelMes(mes, anio);
            return dia >= 1 && dia <= diasMaximos;

        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Valida que la contraseña y su confirmación sean iguales.
     *
     * @param contrasena Contraseña original
     * @param confirmacion Confirmación de contraseña
     * @return true si son iguales, false en caso contrario
     */
    public static boolean sonContraseniasIguales(String contrasena, String confirmacion) {
        if (contrasena == null || confirmacion == null) {
            return false;
        }
        return contrasena.equals(confirmacion);
    }

    /**
     * Valida que un string no esté vacío o sea null.
     *
     * @param texto Texto a validar
     * @return true si no está vacío, false en caso contrario
     */
    public static boolean noEstaVacio(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    /**
     * Valida que un número esté dentro de un rango.
     *
     * @param numero Número a validar
     * @param minimo Valor mínimo (inclusive)
     * @param maximo Valor máximo (inclusive)
     * @return true si está en rango, false en caso contrario
     */
    public static boolean estaDentroDeRango(double numero, double minimo, double maximo) {
        return numero >= minimo && numero <= maximo;
    }

    /**
     * Valida que una edad sea válida (entre 16 y 100 años).
     *
     * @param edad Edad a validar
     * @return true si es válida, false en caso contrario
     */
    public static boolean esEdadValida(int edad) {
        return edad >= 16 && edad <= 100;
    }

    // ==================== MÉTODOS AUXILIARES ====================

    /**
     * Obtiene la cantidad de días de un mes.
     *
     * @param mes Mes (1-12)
     * @param anio Año
     * @return Cantidad de días del mes
     */
    private static int obtenerDiasDelMes(int mes, int anio) {
        switch (mes) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            case 2:
                // Validar año bisiesto
                if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
                    return 29;
                } else {
                    return 28;
                }
            default:
                return 0;
        }
    }

    /**
     * Obtiene un mensaje de error descriptivo para una validación de contraseña.
     *
     * @param contrasena Contraseña a validar
     * @return Mensaje descriptivo del error
     */
    public static String obtenerErrorContrasenia(String contrasena) {
        if (contrasena == null || contrasena.isEmpty()) {
            return "La contraseña no puede estar vacía";
        }

        if (contrasena.length() < 8) {
            return "La contraseña debe tener al menos 8 caracteres";
        }

        if (!contrasena.matches(".*[A-Z].*")) {
            return "La contraseña debe contener al menos una mayúscula";
        }

        if (!contrasena.matches(".*[0-9].*")) {
            return "La contraseña debe contener al menos un número";
        }

        return null; // Sin errores
    }

    /**
     * Obtiene un mensaje de error descriptivo para una validación de email.
     *
     * @param email Email a validar
     * @return Mensaje descriptivo del error
     */
    public static String obtenerErrorEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return "El email no puede estar vacío";
        }

        if (!PATRON_EMAIL.matcher(email.trim()).matches()) {
            return "El formato del email no es válido";
        }

        return null; // Sin errores
    }
}

