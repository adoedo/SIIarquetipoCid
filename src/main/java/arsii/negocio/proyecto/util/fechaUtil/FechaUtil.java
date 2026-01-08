package arsii.negocio.proyecto.util.fechaUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * Utilidades estáticas para manejo de fechas y horas
 * Formateo, parseo y operaciones comunes con fechas
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-15
 */
public class FechaUtil {

    // Formatos estándar comunes
    public static final String FORMATO_DD_MM_YYYY = "dd/MM/yyyy";
    public static final String FORMATO_YYYY_MM_DD = "yyyy-MM-dd";
    public static final String FORMATO_DD_MM_YYYY_HH_MM = "dd/MM/yyyy HH:mm";
    public static final String FORMATO_YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";
    public static final String FORMATO_DD_MM_YYYY_HH_MM_SS = "dd/MM/yyyy HH:mm:ss";
    
    // Zona horaria de Chile
    private static final ZoneId ZONA_CHILE = ZoneId.of("America/Santiago");

    /**
     * Formatea una Date a String con el formato especificado
     * 
     * @param fecha Fecha a formatear
     * @param formato Formato deseado (ej: "dd/MM/yyyy")
     * @return String formateado o null si fecha es null
     */
    public static String format(Date fecha, String formato) {
        if (fecha == null) {
            return null;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(formato, Locale.getDefault());
            return sdf.format(fecha);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error al formatear fecha con formato: " + formato, e);
        }
    }

    /**
     * Formatea una LocalDateTime a String con el formato especificado
     * 
     * @param fechaHora LocalDateTime a formatear
     * @param formato Formato deseado (ej: "dd/MM/yyyy HH:mm")
     * @return String formateado o null si fechaHora es null
     */
    public static String format(LocalDateTime fechaHora, String formato) {
        if (fechaHora == null) {
            return null;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(formato);
            return fechaHora.format(formatter);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error al formatear LocalDateTime con formato: " + formato, e);
        }
    }

    /**
     * Formatea una LocalDate a String con el formato especificado
     * 
     * @param fecha LocalDate a formatear
     * @param formato Formato deseado (ej: "dd/MM/yyyy")
     * @return String formateado o null si fecha es null
     */
    public static String format(LocalDate fecha, String formato) {
        if (fecha == null) {
            return null;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(formato);
            return fecha.format(formatter);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error al formatear LocalDate con formato: " + formato, e);
        }
    }

    /**
     * Parsea un String a Date con el formato especificado
     * 
     * @param fechaStr String a parsear
     * @param formato Formato esperado (ej: "dd/MM/yyyy")
     * @return Date parseada o null si fechaStr es null o vacío
     * @throws IllegalArgumentException si el formato no coincide
     */
    public static Date parse(String fechaStr, String formato) {
        if (fechaStr == null || fechaStr.trim().isEmpty()) {
            return null;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(formato, Locale.getDefault());
            sdf.setLenient(false); // No permitir fechas inválidas (ej: 32/13/2025)
            return sdf.parse(fechaStr.trim());
        } catch (ParseException e) {
            throw new IllegalArgumentException("Error al parsear fecha: " + fechaStr + " con formato: " + formato, e);
        }
    }

    /**
     * Parsea un String a LocalDate con el formato especificado
     * 
     * @param fechaStr String a parsear
     * @param formato Formato esperado (ej: "dd/MM/yyyy")
     * @return LocalDate parseada o null si fechaStr es null o vacío
     * @throws IllegalArgumentException si el formato no coincide
     */
    public static LocalDate parseLocalDate(String fechaStr, String formato) {
        if (fechaStr == null || fechaStr.trim().isEmpty()) {
            return null;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(formato);
            return LocalDate.parse(fechaStr.trim(), formatter);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Error al parsear LocalDate: " + fechaStr + " con formato: " + formato, e);
        }
    }

    /**
     * Parsea un String a LocalDateTime con el formato especificado
     * 
     * @param fechaHoraStr String a parsear
     * @param formato Formato esperado (ej: "dd/MM/yyyy HH:mm")
     * @return LocalDateTime parseada o null si fechaHoraStr es null o vacío
     * @throws IllegalArgumentException si el formato no coincide
     */
    public static LocalDateTime parseLocalDateTime(String fechaHoraStr, String formato) {
        if (fechaHoraStr == null || fechaHoraStr.trim().isEmpty()) {
            return null;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(formato);
            return LocalDateTime.parse(fechaHoraStr.trim(), formatter);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Error al parsear LocalDateTime: " + fechaHoraStr + " con formato: " + formato, e);
        }
    }

    /**
     * Parsea un String a Date de forma segura (retorna null si falla)
     * 
     * @param fechaStr String a parsear
     * @param formato Formato esperado
     * @return Date parseada o null si falla
     */
    public static Date parseSafe(String fechaStr, String formato) {
        try {
            return parse(fechaStr, formato);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Suma días a una fecha
     * 
     * @param fecha Fecha base
     * @param dias Cantidad de días a sumar (puede ser negativo para restar)
     * @return Nueva fecha con días sumados
     */
    public static Date sumarDias(Date fecha, int dias) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.add(Calendar.DAY_OF_MONTH, dias);
        return cal.getTime();
    }

    /**
     * Suma meses a una fecha
     * 
     * @param fecha Fecha base
     * @param meses Cantidad de meses a sumar (puede ser negativo para restar)
     * @return Nueva fecha con meses sumados
     */
    public static Date sumarMeses(Date fecha, int meses) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.add(Calendar.MONTH, meses);
        return cal.getTime();
    }

    /**
     * Suma años a una fecha
     * 
     * @param fecha Fecha base
     * @param anos Cantidad de años a sumar (puede ser negativo para restar)
     * @return Nueva fecha con años sumados
     */
    public static Date sumarAnos(Date fecha, int anos) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.add(Calendar.YEAR, anos);
        return cal.getTime();
    }

    /**
     * Calcula la diferencia en días entre dos fechas
     * 
     * @param fechaInicio Fecha inicial
     * @param fechaFin Fecha final
     * @return Diferencia en días (puede ser negativo si fechaFin < fechaInicio)
     */
    public static long diasEntre(Date fechaInicio, Date fechaFin) {
        if (fechaInicio == null || fechaFin == null) {
            throw new IllegalArgumentException("Las fechas no pueden ser null");
        }
        long diff = fechaFin.getTime() - fechaInicio.getTime();
        return diff / (1000 * 60 * 60 * 24);
    }

    /**
     * Obtiene el inicio del día (00:00:00)
     * 
     * @param fecha Fecha base
     * @return Fecha con hora 00:00:00
     */
    public static Date inicioDia(Date fecha) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /**
     * Obtiene el fin del día (23:59:59)
     * 
     * @param fecha Fecha base
     * @return Fecha con hora 23:59:59
     */
    public static Date finDia(Date fecha) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        return cal.getTime();
    }

    /**
     * Obtiene el inicio del mes (día 1, 00:00:00)
     * 
     * @param fecha Fecha base
     * @return Fecha del primer día del mes
     */
    public static Date inicioMes(Date fecha) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /**
     * Obtiene el fin del mes (último día, 23:59:59)
     * 
     * @param fecha Fecha base
     * @return Fecha del último día del mes
     */
    public static Date finMes(Date fecha) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        return cal.getTime();
    }

    /**
     * Obtiene el inicio del año (1 de enero, 00:00:00)
     * 
     * @param fecha Fecha base
     * @return Fecha del primer día del año
     */
    public static Date inicioAno(Date fecha) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.DAY_OF_YEAR, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /**
     * Obtiene el fin del año (31 de diciembre, 23:59:59)
     * 
     * @param fecha Fecha base
     * @return Fecha del último día del año
     */
    public static Date finAno(Date fecha) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.DAY_OF_YEAR, cal.getActualMaximum(Calendar.DAY_OF_YEAR));
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        return cal.getTime();
    }

    /**
     * Valida si una fecha es válida según el formato
     * 
     * @param fechaStr String a validar
     * @param formato Formato esperado
     * @return true si es válida, false si no
     */
    public static boolean esFechaValida(String fechaStr, String formato) {
        if (fechaStr == null || fechaStr.trim().isEmpty()) {
            return false;
        }
        try {
            parse(fechaStr, formato);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Convierte Date a LocalDateTime (zona horaria de Chile)
     * 
     * @param fecha Date a convertir
     * @return LocalDateTime en zona horaria de Chile
     */
    public static LocalDateTime toLocalDateTime(Date fecha) {
        if (fecha == null) {
            return null;
        }
        Instant instant = fecha.toInstant();
        return LocalDateTime.ofInstant(instant, ZONA_CHILE);
    }

    /**
     * Convierte Date a LocalDate (zona horaria de Chile)
     * 
     * @param fecha Date a convertir
     * @return LocalDate en zona horaria de Chile
     */
    public static LocalDate toLocalDate(Date fecha) {
        if (fecha == null) {
            return null;
        }
        Instant instant = fecha.toInstant();
        return LocalDateTime.ofInstant(instant, ZONA_CHILE).toLocalDate();
    }

    /**
     * Convierte LocalDate a Date
     * 
     * @param localDate LocalDate a convertir
     * @return Date
     */
    public static Date toDate(LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        return Date.from(localDate.atStartOfDay(ZONA_CHILE).toInstant());
    }

    /**
     * Convierte LocalDateTime a Date
     * 
     * @param localDateTime LocalDateTime a convertir
     * @return Date
     */
    public static Date toDate(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        return Date.from(localDateTime.atZone(ZONA_CHILE).toInstant());
    }

    /**
     * Obtiene la fecha y hora actual en zona horaria de Chile
     * 
     * @return LocalDateTime actual
     */
    public static LocalDateTime ahora() {
        return LocalDateTime.now(ZONA_CHILE);
    }

    /**
     * Obtiene la fecha actual (sin hora) en zona horaria de Chile
     * 
     * @return LocalDate actual
     */
    public static LocalDate hoy() {
        return LocalDate.now(ZONA_CHILE);
    }

    /**
     * Verifica si una fecha está dentro de un rango
     * 
     * @param fecha Fecha a verificar
     * @param fechaInicio Inicio del rango (inclusive)
     * @param fechaFin Fin del rango (inclusive)
     * @return true si está en el rango, false si no
     */
    public static boolean estaEnRango(Date fecha, Date fechaInicio, Date fechaFin) {
        if (fecha == null || fechaInicio == null || fechaFin == null) {
            return false;
        }
        return !fecha.before(fechaInicio) && !fecha.after(fechaFin);
    }

    /**
     * Obtiene la edad a partir de una fecha de nacimiento
     * 
     * @param fechaNacimiento Fecha de nacimiento
     * @return Edad en años
     */
    public static int obtenerEdad(Date fechaNacimiento) {
        if (fechaNacimiento == null) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser null");
        }
        Calendar fechaNac = Calendar.getInstance();
        fechaNac.setTime(fechaNacimiento);
        
        Calendar ahora = Calendar.getInstance();
        
        int edad = ahora.get(Calendar.YEAR) - fechaNac.get(Calendar.YEAR);
        
        // Ajustar si aún no ha cumplido años este año
        if (ahora.get(Calendar.DAY_OF_YEAR) < fechaNac.get(Calendar.DAY_OF_YEAR)) {
            edad--;
        }
        
        return edad;
    }
}

