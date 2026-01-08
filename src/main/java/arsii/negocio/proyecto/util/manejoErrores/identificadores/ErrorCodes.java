package arsii.negocio.proyecto.util.manejoErrores.identificadores;

/**
 * Códigos de error estandarizados para el sistema
 * Centraliza todos los códigos de error para consistencia
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
public class ErrorCodes {
    
    // ========================================
    // VALIDACIÓN
    // ========================================
    public static final String VALIDATION_ERROR = "VALIDATION_ERROR";
    public static final String INVALID_ARGUMENT = "INVALID_ARGUMENT";
    public static final String PARSE_ERROR = "PARSE_ERROR";
    public static final String INVALID_JSON = "INVALID_JSON";
    public static final String INVALID_XML = "INVALID_XML";
    
    // ========================================
    // BASE DE DATOS
    // ========================================
    public static final String DB_CONNECTION_ERROR = "DATABASE_CONNECTION_ERROR";
    public static final String DB_INTEGRITY_ERROR = "DATABASE_INTEGRITY_ERROR";
    public static final String DB_NOT_FOUND = "DATABASE_NOT_FOUND";
    public static final String DB_TIMEOUT = "DATABASE_TIMEOUT";
    public static final String DB_DEADLOCK = "DATABASE_DEADLOCK";
    public static final String DB_CONSTRAINT_VIOLATION = "DATABASE_CONSTRAINT_VIOLATION";
    public static final String DB_FOREIGN_KEY_VIOLATION = "DATABASE_FOREIGN_KEY_VIOLATION";
    public static final String DB_UNIQUE_VIOLATION = "DATABASE_UNIQUE_VIOLATION";
    
    // ========================================
    // SERVICIOS EXTERNOS
    // ========================================
    public static final String EXTERNAL_SERVICE_DOWN = "EXTERNAL_SERVICE_DOWN";
    public static final String EXTERNAL_SERVICE_TIMEOUT = "EXTERNAL_SERVICE_TIMEOUT";
    public static final String EXTERNAL_SERVICE_ERROR = "EXTERNAL_SERVICE_ERROR";
    public static final String EXTERNAL_SERVICE_UNAVAILABLE = "EXTERNAL_SERVICE_UNAVAILABLE";
    public static final String EXTERNAL_SERVICE_BAD_REQUEST = "EXTERNAL_SERVICE_BAD_REQUEST";
    public static final String EXTERNAL_SERVICE_UNAUTHORIZED = "EXTERNAL_SERVICE_UNAUTHORIZED";
    public static final String EXTERNAL_SERVICE_FORBIDDEN = "EXTERNAL_SERVICE_FORBIDDEN";
    public static final String EXTERNAL_SERVICE_NOT_FOUND = "EXTERNAL_SERVICE_NOT_FOUND";
    
    // ========================================
    // SISTEMA
    // ========================================
    public static final String SYSTEM_ERROR = "SYSTEM_ERROR";
    public static final String MEMORY_ERROR = "MEMORY_ERROR";
    public static final String STACK_OVERFLOW = "STACK_OVERFLOW";
    public static final String NULL_POINTER = "NULL_POINTER";
    public static final String CLASS_CAST = "CLASS_CAST";
    public static final String ARRAY_INDEX_OUT_OF_BOUNDS = "ARRAY_INDEX_OUT_OF_BOUNDS";
    
    // ========================================
    // NEGOCIO
    // ========================================
    public static final String BUSINESS_LOGIC_ERROR = "BUSINESS_LOGIC_ERROR";
    public static final String INVALID_STATE = "INVALID_STATE";
    public static final String DUPLICATE_ENTRY = "DUPLICATE_ENTRY";
    public static final String INSUFFICIENT_PERMISSIONS = "INSUFFICIENT_PERMISSIONS";
    public static final String RESOURCE_NOT_FOUND = "RESOURCE_NOT_FOUND";
    public static final String RESOURCE_ALREADY_EXISTS = "RESOURCE_ALREADY_EXISTS";
    
    // ========================================
    // RED Y COMUNICACIÓN
    // ========================================
    public static final String NETWORK_ERROR = "NETWORK_ERROR";
    public static final String CONNECTION_TIMEOUT = "CONNECTION_TIMEOUT";
    public static final String CONNECTION_REFUSED = "CONNECTION_REFUSED";
    public static final String DNS_RESOLUTION_ERROR = "DNS_RESOLUTION_ERROR";
    
    // ========================================
    // AUTENTICACIÓN Y AUTORIZACIÓN
    // ========================================
    public static final String AUTHENTICATION_ERROR = "AUTHENTICATION_ERROR";
    public static final String AUTHORIZATION_ERROR = "AUTHORIZATION_ERROR";
    public static final String TOKEN_EXPIRED = "TOKEN_EXPIRED";
    public static final String INVALID_TOKEN = "INVALID_TOKEN";
    public static final String ACCESS_DENIED = "ACCESS_DENIED";
    
    // ========================================
    // ARCHIVOS Y RECURSOS
    // ========================================
    public static final String FILE_NOT_FOUND = "FILE_NOT_FOUND";
    public static final String FILE_ACCESS_DENIED = "FILE_ACCESS_DENIED";
    public static final String FILE_CORRUPTED = "FILE_CORRUPTED";
    public static final String DISK_FULL = "DISK_FULL";
    public static final String INSUFFICIENT_STORAGE = "INSUFFICIENT_STORAGE";
    
    // ========================================
    // CONFIGURACIÓN
    // ========================================
    public static final String CONFIGURATION_ERROR = "CONFIGURATION_ERROR";
    public static final String MISSING_CONFIGURATION = "MISSING_CONFIGURATION";
    public static final String INVALID_CONFIGURATION = "INVALID_CONFIGURATION";
    
    // ========================================
    // CACHE
    // ========================================
    public static final String CACHE_ERROR = "CACHE_ERROR";
    public static final String CACHE_CONNECTION_ERROR = "CACHE_CONNECTION_ERROR";
    public static final String CACHE_TIMEOUT = "CACHE_TIMEOUT";
    
    // ========================================
    // MÉTRICAS Y MONITOREO
    // ========================================
    public static final String METRICS_ERROR = "METRICS_ERROR";
    public static final String HEALTH_CHECK_FAILED = "HEALTH_CHECK_FAILED";
    
    // Constructor privado para evitar instanciación
    private ErrorCodes() {
        throw new UnsupportedOperationException("Esta clase no debe ser instanciada");
    }
}

