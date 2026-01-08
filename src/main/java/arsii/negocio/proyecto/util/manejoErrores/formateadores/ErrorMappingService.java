package arsii.negocio.proyecto.util.manejoErrores.formateadores;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;

import arsii.negocio.proyecto.util.manejoErrores.identificadores.ErrorCodes;
import arsii.negocio.proyecto.util.manejoErrores.respuesta.ErrorDetails;
import lombok.extern.slf4j.Slf4j;

/**
 * Servicio para mapear excepciones a códigos de error estandarizados
 * Centraliza la lógica de categorización de errores
 * Incluye detección automática y mensajes amigables para el usuario
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Slf4j
@Service
public class ErrorMappingService {
    
    /**
     * Mapea cualquier excepción automáticamente sin necesidad de conocer el tipo específico
     * Detecta el tipo de error basándose en el contenido del mensaje y la clase
     */
    public ErrorDetails mapAnyException(Exception ex) {
        log.debug("🔍 Mapeando excepción automáticamente: {} - {}", ex.getClass().getSimpleName(), ex.getMessage());
        
        String message = ex.getMessage();
        String className = ex.getClass().getSimpleName();
        
        // Detección automática por múltiples criterios
        if (isDatabaseException(ex, message, className)) {
            return mapDatabaseError(ex, message);
        } else if (isParseException(ex, message, className)) {
            return mapParseError(ex, message);
        } else if (isExternalServiceException(ex, message, className)) {
            return mapExternalServiceError(ex, message);
        } else if (isValidationException(ex, message, className)) {
            return mapValidationError(ex, message);
        } else if (isSystemException(ex, message, className)) {
            return mapSystemError(ex, message);
        } else {
            return mapGenericError(ex, message);
        }
    }
    
    /**
     * Detecta si es un error de base de datos
     */
    private boolean isDatabaseException(Exception ex, String message, String className) {
        return ex instanceof DataIntegrityViolationException ||
               ex instanceof org.springframework.dao.DataAccessException ||
               ex instanceof org.springframework.dao.EmptyResultDataAccessException ||
               ex instanceof org.springframework.dao.IncorrectResultSizeDataAccessException ||
               ex instanceof org.springframework.dao.InvalidDataAccessApiUsageException ||
               ex instanceof org.springframework.dao.InvalidDataAccessResourceUsageException ||
               ex instanceof org.springframework.dao.DataAccessResourceFailureException ||
               ex instanceof org.springframework.dao.DataRetrievalFailureException ||
               ex instanceof org.springframework.dao.TransientDataAccessException ||
               ex instanceof org.springframework.dao.NonTransientDataAccessException ||
               (message != null && (
                   message.contains("ORA-") ||
                   message.contains("SQL") ||
                   message.contains("database") ||
                   message.contains("constraint") ||
                   message.contains("foreign key") ||
                   message.contains("unique") ||
                   message.contains("integrity") ||
                   message.contains("connection") ||
                   message.contains("timeout") ||
                   message.contains("deadlock")
               ));
    }
    
    /**
     * Detecta si es un error de parseo
     */
    private boolean isParseException(Exception ex, String message, String className) {
        return ex instanceof HttpMessageNotReadableException ||
               ex instanceof com.fasterxml.jackson.core.JsonParseException ||
               ex instanceof com.fasterxml.jackson.databind.JsonMappingException ||
               ex instanceof org.springframework.web.bind.MissingServletRequestParameterException ||
               ex instanceof org.springframework.web.method.annotation.MethodArgumentTypeMismatchException ||
               (message != null && (
                   message.contains("JSON") ||
                   message.contains("XML") ||
                   message.contains("parse") ||
                   message.contains("format") ||
                   message.contains("Invalid JSON") ||
                   message.contains("Unexpected character") ||
                   message.contains("Unrecognized field")
               ));
    }
    
    /**
     * Detecta si es un error de servicios externos
     */
    private boolean isExternalServiceException(Exception ex, String message, String className) {
        return ex instanceof RestClientException ||
               ex instanceof org.springframework.web.client.ResourceAccessException ||
               ex instanceof org.springframework.web.client.HttpClientErrorException ||
               ex instanceof org.springframework.web.client.HttpServerErrorException ||
               ex instanceof org.springframework.web.client.UnknownHttpStatusCodeException ||
               ex instanceof java.net.ConnectException ||
               ex instanceof java.net.SocketTimeoutException ||
               ex instanceof java.net.UnknownHostException ||
               (message != null && (
                   message.contains("timeout") ||
                   message.contains("timed out") ||
                   message.contains("connection refused") ||
                   message.contains("connect") ||
                   message.contains("503") ||
                   message.contains("502") ||
                   message.contains("504") ||
                   message.contains("404") ||
                   message.contains("401") ||
                   message.contains("403") ||
                   message.contains("400") ||
                   message.contains("external") ||
                   message.contains("service") ||
                   message.contains("host") ||
                   message.contains("network")
               ));
    }
    
    /**
     * Detecta si es un error de validación
     */
    private boolean isValidationException(Exception ex, String message, String className) {
        return ex instanceof IllegalArgumentException ||
               ex instanceof java.lang.IllegalStateException ||
               ex instanceof org.springframework.web.bind.MethodArgumentNotValidException ||
               (message != null && (
                   message.contains("validation") ||
                   message.contains("invalid") ||
                   message.contains("required") ||
                   message.contains("must not be") ||
                   message.contains("must be") ||
                   message.contains("size must be") ||
                   message.contains("length must be")
               ));
    }
    
    /**
     * Detecta si es un error del sistema
     */
    private boolean isSystemException(Exception ex, String message, String className) {
        return ex instanceof NullPointerException ||
               ex instanceof ArrayIndexOutOfBoundsException ||
               ex instanceof ClassCastException ||
               ex instanceof java.lang.ClassNotFoundException ||
               ex instanceof java.lang.NoSuchMethodException ||
               ex instanceof java.lang.NoSuchFieldException ||
               ex instanceof java.lang.InstantiationException ||
               ex instanceof java.lang.IllegalAccessException ||
               ex instanceof java.lang.reflect.InvocationTargetException ||
               (message != null && (
                   message.contains("NullPointer") ||
                   message.contains("OutOfMemory") ||
                   message.contains("StackOverflow") ||
                   message.contains("ClassCast") ||
                   message.contains("ArrayIndex") ||
                   message.contains("NoSuchMethod") ||
                   message.contains("ClassNotFoundException")
               ));
    }
    
    /**
     * Mapea errores de base de datos con detección automática de subtipos
     */
    private ErrorDetails mapDatabaseError(Exception ex, String message) {
        log.debug("🗄️ Mapeando error de BD: {}", message);
        
        String errorCode = ErrorCodes.DB_INTEGRITY_ERROR;
        
        // Detectar tipo específico de error de base de datos
        if (message != null) {
            String upperMessage = message.toUpperCase();
            if (upperMessage.contains("ORA-02291") || upperMessage.contains("FOREIGN KEY") || 
                upperMessage.contains("REFERENCED")) {
                errorCode = ErrorCodes.DB_FOREIGN_KEY_VIOLATION;
            } else if (upperMessage.contains("ORA-00001") || upperMessage.contains("UNIQUE CONSTRAINT") ||
                       upperMessage.contains("UNIQUE KEY")) {
                errorCode = ErrorCodes.DB_UNIQUE_VIOLATION;
            } else if (upperMessage.contains("ORA-02290") || upperMessage.contains("CHECK CONSTRAINT")) {
                errorCode = ErrorCodes.DB_CONSTRAINT_VIOLATION;
            } else if (upperMessage.contains("ORA-01400") || upperMessage.contains("CANNOT INSERT NULL") ||
                       upperMessage.contains("NOT NULL")) {
                errorCode = ErrorCodes.DB_CONSTRAINT_VIOLATION;
            } else if (upperMessage.contains("ORA-00942") || upperMessage.contains("TABLE OR VIEW DOES NOT EXIST") ||
                       upperMessage.contains("TABLE DOES NOT EXIST")) {
                errorCode = ErrorCodes.DB_NOT_FOUND;
            } else if (upperMessage.contains("ORA-12170") || upperMessage.contains("ORA-12535") ||
                       (upperMessage.contains("TIMEOUT") && upperMessage.contains("DATABASE"))) {
                errorCode = ErrorCodes.DB_TIMEOUT;
            } else if (upperMessage.contains("ORA-00060") || upperMessage.contains("DEADLOCK")) {
                errorCode = ErrorCodes.DB_DEADLOCK;
            } else if (upperMessage.contains("ORA-12541") || upperMessage.contains("ORA-12514") ||
                       upperMessage.contains("TNS") || (upperMessage.contains("CONNECTION") && 
                       (upperMessage.contains("REFUSED") || upperMessage.contains("FAILED")))) {
                errorCode = ErrorCodes.DB_CONNECTION_ERROR;
            }
        }
        
        return ErrorDetails.databaseError(
            errorCode,
            "Error de base de datos: " + message
        );
    }
    
    /**
     * Mapea errores de parseo con detección automática
     */
    private ErrorDetails mapParseError(Exception ex, String message) {
        log.debug("📝 Mapeando error de parseo: {}", message);
        
        String errorCode = ErrorCodes.PARSE_ERROR;
        
        // Detectar tipo específico de error de parseo
        if (ex instanceof com.fasterxml.jackson.core.JsonParseException ||
            ex instanceof com.fasterxml.jackson.databind.JsonMappingException) {
            errorCode = ErrorCodes.INVALID_JSON;
        } else if (message != null) {
            String upperMessage = message.toUpperCase();
            if (upperMessage.contains("JSON") || upperMessage.contains("JACKSON")) {
                errorCode = ErrorCodes.INVALID_JSON;
            } else if (upperMessage.contains("XML") || upperMessage.contains("SAX") || 
                       upperMessage.contains("DOM")) {
                errorCode = ErrorCodes.INVALID_XML;
            }
        }
        
        return ErrorDetails.parseError(
            errorCode,
            "Error de parseo: " + message
        );
    }
    
    /**
     * Mapea errores de servicios externos con detección automática
     */
    private ErrorDetails mapExternalServiceError(Exception ex, String message) {
        log.debug("🌐 Mapeando error de servicio externo: {}", message);
        
        String errorCode = ErrorCodes.EXTERNAL_SERVICE_ERROR;
        
        // Detectar tipo específico de error de servicio externo
        if (message != null) {
            String upperMessage = message.toUpperCase();
            
            // Detectar códigos HTTP primero
            if (upperMessage.contains(" 503 ") || upperMessage.contains("503 SERVICE UNAVAILABLE")) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_UNAVAILABLE;
            } else if (upperMessage.contains(" 404 ") || upperMessage.contains("404 NOT FOUND")) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_NOT_FOUND;
            } else if (upperMessage.contains(" 401 ") || upperMessage.contains("401 UNAUTHORIZED")) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_UNAUTHORIZED;
            } else if (upperMessage.contains(" 403 ") || upperMessage.contains("403 FORBIDDEN")) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_FORBIDDEN;
            } else if (upperMessage.contains(" 400 ") || upperMessage.contains("400 BAD REQUEST")) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_BAD_REQUEST;
            }
            // Detectar por tipo de excepción o mensaje
            else if (ex instanceof java.net.SocketTimeoutException || 
                     upperMessage.contains("TIMEOUT") || upperMessage.contains("TIMED OUT")) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_TIMEOUT;
            } else if (ex instanceof java.net.ConnectException || 
                       upperMessage.contains("CONNECTION REFUSED") || 
                       upperMessage.contains("CONNECTION REFUSED")) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_DOWN;
            } else if (ex instanceof java.net.UnknownHostException || 
                       upperMessage.contains("UNKNOWN HOST") || 
                       upperMessage.contains("HOST UNRESOLVED")) {
                errorCode = ErrorCodes.DNS_RESOLUTION_ERROR;
            }
        }
        
        // Si es una excepción HTTP específica, extraer código
        if (ex instanceof org.springframework.web.client.HttpClientErrorException) {
            org.springframework.web.client.HttpClientErrorException httpEx = 
                (org.springframework.web.client.HttpClientErrorException) ex;
            int statusCode = httpEx.getStatusCode().value();
            if (statusCode == 400) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_BAD_REQUEST;
            } else if (statusCode == 401) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_UNAUTHORIZED;
            } else if (statusCode == 403) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_FORBIDDEN;
            } else if (statusCode == 404) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_NOT_FOUND;
            }
        } else if (ex instanceof org.springframework.web.client.HttpServerErrorException) {
            org.springframework.web.client.HttpServerErrorException httpEx = 
                (org.springframework.web.client.HttpServerErrorException) ex;
            int statusCode = httpEx.getStatusCode().value();
            if (statusCode == 503) {
                errorCode = ErrorCodes.EXTERNAL_SERVICE_UNAVAILABLE;
            }
        }
        
        return ErrorDetails.externalServiceError(
            errorCode,
            "Error en servicio externo: " + message
        );
    }
    
    /**
     * Mapea errores de validación
     */
    private ErrorDetails mapValidationError(Exception ex, String message) {
        log.debug("✅ Mapeando error de validación: {}", message);
        
        return ErrorDetails.validationError(
            ErrorCodes.INVALID_ARGUMENT,
            "Error de validación: " + message
        );
    }
    
    /**
     * Mapea errores del sistema con detección automática
     */
    private ErrorDetails mapSystemError(Exception ex, String message) {
        log.debug("💻 Mapeando error del sistema: {}", message);
        
        String errorCode = ErrorCodes.SYSTEM_ERROR;
        
        // Detectar tipo específico de error del sistema por tipo de excepción
        if (ex instanceof NullPointerException) {
            errorCode = ErrorCodes.NULL_POINTER;
        } else if (ex instanceof ArrayIndexOutOfBoundsException || 
                   ex instanceof java.lang.IndexOutOfBoundsException) {
            errorCode = ErrorCodes.ARRAY_INDEX_OUT_OF_BOUNDS;
        } else if (ex instanceof ClassCastException) {
            errorCode = ErrorCodes.CLASS_CAST;
        } else if (message != null) {
            String upperMessage = message.toUpperCase();
            if (upperMessage.contains("OUTOFMEMORY") || upperMessage.contains("OUT OF MEMORY") ||
                (upperMessage.contains("MEMORY") && upperMessage.contains("ERROR"))) {
                errorCode = ErrorCodes.MEMORY_ERROR;
            } else if (upperMessage.contains("STACKOVERFLOW") || upperMessage.contains("STACK OVERFLOW")) {
                errorCode = ErrorCodes.STACK_OVERFLOW;
            } else if (upperMessage.contains("NULLPOINTER") || upperMessage.contains("NULL POINTER")) {
                errorCode = ErrorCodes.NULL_POINTER;
            } else if (upperMessage.contains("CLASS CAST") || upperMessage.contains("CAST")) {
                errorCode = ErrorCodes.CLASS_CAST;
            } else if (upperMessage.contains("ARRAY INDEX") || upperMessage.contains("INDEX OUT OF BOUNDS")) {
                errorCode = ErrorCodes.ARRAY_INDEX_OUT_OF_BOUNDS;
            }
        }
        
        return ErrorDetails.systemError(
            errorCode,
            "Error del sistema: " + message
        );
    }
    
    /**
     * Mapea errores genéricos
     */
    private ErrorDetails mapGenericError(Exception ex, String message) {
        log.debug("❓ Mapeando error genérico: {}", message);
        
        return ErrorDetails.systemError(
            ErrorCodes.SYSTEM_ERROR,
            "Error no categorizado: " + message
        );
    }
    
    // Métodos legacy para compatibilidad
    public ErrorDetails mapDatabaseIntegrityError(DataIntegrityViolationException ex) {
        return mapDatabaseError(ex, ex.getMessage());
    }
    
    public ErrorDetails mapParseError(HttpMessageNotReadableException ex) {
        return mapParseError(ex, ex.getMessage());
    }
    
    public ErrorDetails mapExternalServiceError(RestClientException ex) {
        return mapExternalServiceError(ex, ex.getMessage());
    }
    
    public ErrorDetails mapIllegalArgumentError(IllegalArgumentException ex) {
        return mapValidationError(ex, ex.getMessage());
    }
    
    public ErrorDetails mapGenericError(Exception ex) {
        return mapGenericError(ex, ex.getMessage());
    }
    
    public ErrorDetails mapBusinessError(String codigo, String mensaje, String sugerencia) {
        log.debug("💼 Mapeando error de negocio: {} - {}", codigo, mensaje);
        
        return ErrorDetails.businessError(
            codigo,
            mensaje
        );
    }
    
    public ErrorDetails mapValidationError(String codigo, String mensaje) {
        log.debug("✅ Mapeando error de validación: {} - {}", codigo, mensaje);
        
        return ErrorDetails.validationError(
            codigo,
            mensaje
        );
    }
}

