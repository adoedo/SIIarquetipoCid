package arsii.negocio.proyecto.util.conversion;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.util.Locale;

/**
 * Utilidades estáticas para conversión segura de tipos
 * Manejo de errores con valores por defecto o null
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-15
 */
public class TypeConverter {

    /**
     * Convierte String a Integer de forma segura
     * 
     * @param valor String a convertir
     * @param valorPorDefecto Valor a retornar si la conversión falla
     * @return Integer convertido o valorPorDefecto
     */
    public static Integer toInteger(String valor, Integer valorPorDefecto) {
        if (valor == null || valor.trim().isEmpty()) {
            return valorPorDefecto;
        }
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            return valorPorDefecto;
        }
    }

    /**
     * Convierte String a Integer de forma segura (retorna null si falla)
     * 
     * @param valor String a convertir
     * @return Integer convertido o null
     */
    public static Integer toIntegerSafe(String valor) {
        return toInteger(valor, null);
    }

    /**
     * Convierte String a Integer (lanza excepción si falla)
     * 
     * @param valor String a convertir
     * @return Integer convertido
     * @throws NumberFormatException si no se puede convertir
     */
    public static Integer toInteger(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new NumberFormatException("No se puede convertir null o vacío a Integer");
        }
        return Integer.parseInt(valor.trim());
    }

    /**
     * Convierte String a Long de forma segura
     * 
     * @param valor String a convertir
     * @param valorPorDefecto Valor a retornar si la conversión falla
     * @return Long convertido o valorPorDefecto
     */
    public static Long toLong(String valor, Long valorPorDefecto) {
        if (valor == null || valor.trim().isEmpty()) {
            return valorPorDefecto;
        }
        try {
            return Long.parseLong(valor.trim());
        } catch (NumberFormatException e) {
            return valorPorDefecto;
        }
    }

    /**
     * Convierte String a Long de forma segura (retorna null si falla)
     * 
     * @param valor String a convertir
     * @return Long convertido o null
     */
    public static Long toLongSafe(String valor) {
        return toLong(valor, null);
    }

    /**
     * Convierte String a Long (lanza excepción si falla)
     * 
     * @param valor String a convertir
     * @return Long convertido
     * @throws NumberFormatException si no se puede convertir
     */
    public static Long toLong(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new NumberFormatException("No se puede convertir null o vacío a Long");
        }
        return Long.parseLong(valor.trim());
    }

    /**
     * Convierte String a Double de forma segura
     * 
     * @param valor String a convertir
     * @param valorPorDefecto Valor a retornar si la conversión falla
     * @return Double convertido o valorPorDefecto
     */
    public static Double toDouble(String valor, Double valorPorDefecto) {
        if (valor == null || valor.trim().isEmpty()) {
            return valorPorDefecto;
        }
        try {
            return Double.parseDouble(valor.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            return valorPorDefecto;
        }
    }

    /**
     * Convierte String a Double de forma segura (retorna null si falla)
     * 
     * @param valor String a convertir
     * @return Double convertido o null
     */
    public static Double toDoubleSafe(String valor) {
        return toDouble(valor, null);
    }

    /**
     * Convierte String a Double con formato local (ej: "1.234,56" para Chile)
     * 
     * @param valor String a convertir
     * @param locale Locale para el formato (ej: Locale.CHILE)
     * @param valorPorDefecto Valor a retornar si la conversión falla
     * @return Double convertido o valorPorDefecto
     */
    public static Double toDouble(String valor, Locale locale, Double valorPorDefecto) {
        if (valor == null || valor.trim().isEmpty()) {
            return valorPorDefecto;
        }
        try {
            DecimalFormatSymbols symbols = new DecimalFormatSymbols(locale);
            DecimalFormat format = new DecimalFormat("#,##0.00", symbols);
            Number number = format.parse(valor.trim());
            return number.doubleValue();
        } catch (ParseException e) {
            return valorPorDefecto;
        }
    }

    /**
     * Convierte String a Double (lanza excepción si falla)
     * 
     * @param valor String a convertir
     * @return Double convertido
     * @throws NumberFormatException si no se puede convertir
     */
    public static Double toDouble(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new NumberFormatException("No se puede convertir null o vacío a Double");
        }
        return Double.parseDouble(valor.trim().replace(",", "."));
    }

    /**
     * Convierte String a BigDecimal de forma segura
     * 
     * @param valor String a convertir
     * @param valorPorDefecto Valor a retornar si la conversión falla
     * @return BigDecimal convertido o valorPorDefecto
     */
    public static BigDecimal toBigDecimal(String valor, BigDecimal valorPorDefecto) {
        if (valor == null || valor.trim().isEmpty()) {
            return valorPorDefecto;
        }
        try {
            return new BigDecimal(valor.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            return valorPorDefecto;
        }
    }

    /**
     * Convierte String a BigDecimal de forma segura (retorna null si falla)
     * 
     * @param valor String a convertir
     * @return BigDecimal convertido o null
     */
    public static BigDecimal toBigDecimalSafe(String valor) {
        return toBigDecimal(valor, null);
    }

    /**
     * Convierte String a Boolean de forma segura
     * Valores considerados true: "true", "1", "yes", "sí", "si"
     * 
     * @param valor String a convertir
     * @param valorPorDefecto Valor a retornar si no es reconocible
     * @return Boolean convertido o valorPorDefecto
     */
    public static Boolean toBoolean(String valor, Boolean valorPorDefecto) {
        if (valor == null || valor.trim().isEmpty()) {
            return valorPorDefecto;
        }
        String valorLower = valor.trim().toLowerCase();
        if ("true".equals(valorLower) || "1".equals(valorLower) || 
            "yes".equals(valorLower) || "si".equals(valorLower) || "sí".equals(valorLower)) {
            return true;
        }
        if ("false".equals(valorLower) || "0".equals(valorLower) || 
            "no".equals(valorLower)) {
            return false;
        }
        return valorPorDefecto;
    }

    /**
     * Convierte String a Boolean de forma segura (retorna null si no es reconocible)
     * 
     * @param valor String a convertir
     * @return Boolean convertido o null
     */
    public static Boolean toBooleanSafe(String valor) {
        return toBoolean(valor, null);
    }

    /**
     * Convierte Object a String de forma segura
     * 
     * @param valor Object a convertir
     * @param valorPorDefecto Valor a retornar si es null
     * @return String convertido o valorPorDefecto
     */
    public static String toString(Object valor, String valorPorDefecto) {
        return valor != null ? valor.toString() : valorPorDefecto;
    }

    /**
     * Convierte Object a String de forma segura (retorna null si es null)
     * 
     * @param valor Object a convertir
     * @return String convertido o null
     */
    public static String toStringSafe(Object valor) {
        return toString(valor, null);
    }

    /**
     * Convierte Object a String (retorna cadena vacía si es null)
     * 
     * @param valor Object a convertir
     * @return String convertido o cadena vacía
     */
    public static String toString(Object valor) {
        return toString(valor, "");
    }

    // VALIDACIONES

    /**
     * Verifica si un String puede convertirse a Integer
     * 
     * @param valor String a verificar
     * @return true si es convertible, false si no
     */
    public static boolean isInteger(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return false;
        }
        try {
            Integer.parseInt(valor.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Verifica si un String puede convertirse a Long
     * 
     * @param valor String a verificar
     * @return true si es convertible, false si no
     */
    public static boolean isLong(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return false;
        }
        try {
            Long.parseLong(valor.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Verifica si un String puede convertirse a Double
     * 
     * @param valor String a verificar
     * @return true si es convertible, false si no
     */
    public static boolean isDouble(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(valor.trim().replace(",", "."));
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Verifica si un String puede convertirse a Boolean
     * 
     * @param valor String a verificar
     * @return true si es reconocible como boolean, false si no
     */
    public static boolean isBoolean(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return false;
        }
        String valorLower = valor.trim().toLowerCase();
        return "true".equals(valorLower) || "false".equals(valorLower) ||
               "1".equals(valorLower) || "0".equals(valorLower) ||
               "yes".equals(valorLower) || "no".equals(valorLower) ||
               "si".equals(valorLower) || "sí".equals(valorLower);
    }

    /**
     * Convierte cualquier Number a Integer de forma segura
     * 
     * @param numero Number a convertir
     * @param valorPorDefecto Valor a retornar si es null
     * @return Integer convertido o valorPorDefecto
     */
    public static Integer toInteger(Number numero, Integer valorPorDefecto) {
        if (numero == null) {
            return valorPorDefecto;
        }
        return numero.intValue();
    }

    /**
     * Convierte cualquier Number a Long de forma segura
     * 
     * @param numero Number a convertir
     * @param valorPorDefecto Valor a retornar si es null
     * @return Long convertido o valorPorDefecto
     */
    public static Long toLong(Number numero, Long valorPorDefecto) {
        if (numero == null) {
            return valorPorDefecto;
        }
        return numero.longValue();
    }

    /**
     * Convierte cualquier Number a Double de forma segura
     * 
     * @param numero Number a convertir
     * @param valorPorDefecto Valor a retornar si es null
     * @return Double convertido o valorPorDefecto
     */
    public static Double toDouble(Number numero, Double valorPorDefecto) {
        if (numero == null) {
            return valorPorDefecto;
        }
        return numero.doubleValue();
    }
}

