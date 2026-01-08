package arsii.negocio.proyecto.util.validacion.reglas;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * Servicio de validación centralizado para reutilizar validaciones comunes
 * Basado en las reglas de negocio del proyecto original SCT
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Service
public class ValidationService {

    /**
     * Valida que un campo de texto no sea nulo o vacío
     * 
     * @param value valor a validar
     * @param fieldName nombre del campo para el mensaje de error
     * @return true si es válido, false si no
     */
    public boolean isValidString(String value, String fieldName) {
        return StringUtils.hasText(value);
    }

    /**
     * Valida que un campo de texto no sea nulo o vacío
     * 
     * @param value valor a validar
     * @param fieldName nombre del campo para el mensaje de error
     * @return true si es válido, false si no
     */
    public boolean isValidString(String value) {
        return StringUtils.hasText(value);
    }

    /**
     * Valida que un campo numérico no sea nulo
     * 
     * @param value valor a validar
     * @param fieldName nombre del campo para el mensaje de error
     * @return true si es válido, false si no
     */
    public boolean isValidNumber(Number value, String fieldName) {
        return value != null;
    }

    /**
     * Valida que un campo numérico no sea nulo
     * 
     * @param value valor a validar
     * @return true si es válido, false si no
     */
    public boolean isValidNumber(Number value) {
        return value != null;
    }

    /**
     * Valida que un flag sea 0 o 1 (según el modelo original SCT)
     * 
     * @param value valor a validar
     * @param fieldName nombre del campo para el mensaje de error
     * @return true si es válido, false si no
     */
    public boolean isValidFlag(Integer value, String fieldName) {
        return value != null && (value == 0 || value == 1);
    }

    /**
     * Valida que un flag sea 0 o 1 (según el modelo original SCT)
     * 
     * @param value valor a validar
     * @return true si es válido, false si no
     */
    public boolean isValidFlag(Integer value) {
        return value != null && (value == 0 || value == 1);
    }

    /**
     * Valida que un objeto no sea nulo
     * 
     * @param value valor a validar
     * @param fieldName nombre del campo para el mensaje de error
     * @return true si es válido, false si no
     */
    public boolean isNotNull(Object value, String fieldName) {
        return value != null;
    }

    /**
     * Valida que un objeto no sea nulo
     * 
     * @param value valor a validar
     * @return true si es válido, false si no
     */
    public boolean isNotNull(Object value) {
        return value != null;
    }

    /**
     * Valida que una lista no sea nula o vacía
     * 
     * @param list lista a validar
     * @param fieldName nombre del campo para el mensaje de error
     * @return true si es válido, false si no
     */
    public boolean isValidList(java.util.List<?> list, String fieldName) {
        return list != null && !list.isEmpty();
    }

    /**
     * Valida que una lista no sea nula o vacía
     * 
     * @param list lista a validar
     * @return true si es válido, false si no
     */
    public boolean isValidList(java.util.List<?> list) {
        return list != null && !list.isEmpty();
    }

    /**
     * Genera un mensaje de error para campo obligatorio
     * 
     * @param fieldName nombre del campo
     * @return mensaje de error formateado
     */
    public String getRequiredFieldMessage(String fieldName) {
        return String.format("El campo '%s' es obligatorio", fieldName);
    }

    /**
     * Genera un mensaje de error para campo inválido
     * 
     * @param fieldName nombre del campo
     * @param expectedValue valor esperado
     * @return mensaje de error formateado
     */
    public String getInvalidFieldMessage(String fieldName, String expectedValue) {
        return String.format("El campo '%s' debe ser %s", fieldName, expectedValue);
    }

    /**
     * Genera un mensaje de error para campo con valor inválido
     * 
     * @param fieldName nombre del campo
     * @param receivedValue valor recibido
     * @param expectedValue valor esperado
     * @return mensaje de error formateado
     */
    public String getInvalidValueMessage(String fieldName, Object receivedValue, String expectedValue) {
        return String.format("El campo '%s' con valor '%s' debe ser %s", fieldName, receivedValue, expectedValue);
    }
}

