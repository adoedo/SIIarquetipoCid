package arsii.negocio.proyecto.util.manejoErrores.identificadores;

/**
 * Categorías de error para clasificación y manejo
 * Permite agrupar errores por tipo para mejor organización
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
public enum ErrorCategory {
    
    /**
     * Errores de validación de datos de entrada
     * Ejemplos: campos obligatorios, formato inválido, etc.
     */
    VALIDATION("VALIDATION", "Errores de validación"),
    
    /**
     * Errores relacionados con la base de datos
     * Ejemplos: conexión, integridad, timeouts, etc.
     */
    DATABASE("DATABASE", "Errores de base de datos"),
    
    /**
     * Errores de servicios externos
     * Ejemplos: microservicios, APIs externas, etc.
     */
    EXTERNAL("EXTERNAL", "Errores de servicios externos"),
    
    /**
     * Errores de parseo de datos
     * Ejemplos: JSON mal formado, XML inválido, etc.
     */
    PARSE("PARSE", "Errores de parseo"),
    
    /**
     * Errores de lógica de negocio
     * Ejemplos: reglas de negocio, estados inválidos, etc.
     */
    BUSINESS("BUSINESS", "Errores de lógica de negocio"),
    
    /**
     * Errores del sistema
     * Ejemplos: memoria, recursos, configuración, etc.
     */
    SYSTEM("SYSTEM", "Errores del sistema"),
    
    /**
     * Errores de red y comunicación
     * Ejemplos: timeouts, conexiones, DNS, etc.
     */
    NETWORK("NETWORK", "Errores de red"),
    
    /**
     * Errores de autenticación y autorización
     * Ejemplos: tokens, permisos, acceso denegado, etc.
     */
    AUTH("AUTH", "Errores de autenticación"),
    
    /**
     * Errores de archivos y recursos
     * Ejemplos: archivos no encontrados, permisos, etc.
     */
    RESOURCE("RESOURCE", "Errores de recursos"),
    
    /**
     * Errores de configuración
     * Ejemplos: configuraciones faltantes, inválidas, etc.
     */
    CONFIG("CONFIG", "Errores de configuración"),
    
    /**
     * Errores de cache
     * Ejemplos: conexión a cache, timeouts, etc.
     */
    CACHE("CACHE", "Errores de cache"),
    
    /**
     * Errores de monitoreo y métricas
     * Ejemplos: health checks, métricas, etc.
     */
    MONITORING("MONITORING", "Errores de monitoreo");
    
    private final String code;
    private final String description;
    
    ErrorCategory(String code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getDescription() {
        return description;
    }
    
    /**
     * Obtiene la categoría por código
     */
    public static ErrorCategory fromCode(String code) {
        for (ErrorCategory category : values()) {
            if (category.code.equals(code)) {
                return category;
            }
        }
        return SYSTEM; // Por defecto
    }
}

