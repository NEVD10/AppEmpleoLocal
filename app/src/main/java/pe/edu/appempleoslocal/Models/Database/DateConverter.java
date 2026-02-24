package pe.edu.appempleoslocal.Models.Database;

import androidx.room.TypeConverter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Convertidor de tipos para Room.
 * Convierte entre Date de Java y String para almacenamiento en la BD.
 */
public class DateConverter {

    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());

    /**
     * Convierte Date a String.
     *
     * @param date Objeto Date
     * @return String en formato ISO 8601
     */
    @TypeConverter
    public static String fromDate(Date date) {
        if (date == null) {
            return null;
        }
        return sdf.format(date);
    }

    /**
     * Convierte String a Date.
     *
     * @param dateString String en formato ISO 8601
     * @return Objeto Date
     */
    @TypeConverter
    public static Date toDate(String dateString) {
        if (dateString == null || dateString.isEmpty()) {
            return null;
        }
        try {
            return sdf.parse(dateString);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Convierte String (fecha en formato yyyy-MM-dd) a Date.
     *
     * @param dateString String en formato yyyy-MM-dd
     * @return Objeto Date
     */
    public static Date stringToDate(String dateString) {
        if (dateString == null || dateString.isEmpty()) {
            return null;
        }
        try {
            SimpleDateFormat simpleSdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            return simpleSdf.parse(dateString);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Convierte Date a String en formato yyyy-MM-dd.
     *
     * @param date Objeto Date
     * @return String en formato yyyy-MM-dd
     */
    public static String dateToString(Date date) {
        if (date == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleSdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            return simpleSdf.format(date);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

