package arsii.negocio.proyecto.util.comun.constante;

/**
 * Constantes del sistema de monitoreo
 * Centraliza todas las constantes utilizadas en el sistema de monitoreo
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-05
 */
public class MonitoringConstants {
    
    // ========================================
    // LÍMITES DE MEMORIA
    // ========================================
    public static final int DEFAULT_MAX_METHODS_IN_MEMORY = 100;
    public static final double DEFAULT_MEMORY_LIMIT_MB = 10.0;
    
    // ========================================
    // UMBRALES POR DEFECTO
    // ========================================
    public static final long DEFAULT_SLOW_THRESHOLD_MS = 1000;
    public static final long DEFAULT_CRITICAL_THRESHOLD_MS = 5000;
    public static final double DEFAULT_MEMORY_THRESHOLD_MB = 50.0;
    public static final double DEFAULT_CRITICAL_MEMORY_THRESHOLD_MB = 100.0;
    
    // ========================================
    // ESTADOS DE EJECUCIÓN
    // ========================================
    public static final String STATUS_SUCCESS = "SUCCESS";
    public static final String STATUS_ERROR = "ERROR";
    
    // ========================================
    // NIVELES DE PERFORMANCE
    // ========================================
    public static final String LEVEL_FAST = "✅ MÉTODO RÁPIDO";
    public static final String LEVEL_SLOW = "🐌 MÉTODO LENTO";
    public static final String LEVEL_CRITICAL = "🚨 MÉTODO CRÍTICO";
    
    // ========================================
    // NIVELES DE MEMORIA
    // ========================================
    public static final String MEMORY_NORMAL = "✅ MEMORIA NORMAL";
    public static final String MEMORY_HIGH = "⚠️ MEMORIA ALTA";
    public static final String MEMORY_CRITICAL = "🚨 MEMORIA CRÍTICA";
    public static final String MEMORY_NOT_TRACKED = "📊 MEMORIA NO MONITOREADA";
    
    // ========================================
    // CONFIGURACIÓN DE LOGGING
    // ========================================
    public static final String METRICS_LOGGER_NAME = "METRICS";
    
    // ========================================
    // FORMATOS DE FECHA
    // ========================================
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String TIME_FORMAT = "HH:mm:ss.SSS";
    public static final String TIME_FORMAT_UNIQUE = "HHmmssSSS";
    
    // ========================================
    // CONVERSIONES
    // ========================================
    public static final double BYTES_TO_MB_DIVISOR = 1024.0 * 1024.0;
    
    // ========================================
    // MENSAJES DE LIMPIEZA
    // ========================================
    public static final String MEMORY_CLEANED = "🧹 MEMORIA LIMPIADA: {} métodos removidos para liberar memoria";
    public static final String METRICS_CLEARED = "🧹 MÉTRICAS LIMPIADAS - {}";
    public static final String MEMORY_LIMIT_EXCEEDED = "🚨 LÍMITE EXCEDIDO: Métricas ocupan {} MB (límite: {} MB) - Limpiando todas las métricas";
    public static final String CLEANUP_COMPLETED = "🧹 LIMPIEZA COMPLETADA: Métricas limpiadas";
}

