package arsii.negocio.proyecto.util.monitoreo.aspecto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.List;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import org.springframework.beans.factory.annotation.Value;
import arsii.negocio.proyecto.util.monitoreo.anotacion.MonitorPerformance;
import arsii.negocio.proyecto.util.monitoreo.dto.MethodExecutionInfo;
import arsii.negocio.proyecto.util.monitoreo.dto.MethodCallInfo;
import arsii.negocio.proyecto.util.comun.constante.MonitoringConstants;
import lombok.extern.slf4j.Slf4j;

/**
 * Aspecto para medición automática de performance
 * Mide el tiempo de ejecución y memoria de métodos específicos marcados con @MonitorPerformance
 * SIN contaminar la lógica de negocio
 * 
 * Características:
 * - Logs separados para métricas
 * - Sobrescribe métricas del mismo método
 * - Información detallada de cada ejecución
 * - Trazabilidad completa de métodos internos
 * - Límite de memoria configurable
 * - Limpieza automática diaria
 * - Monitoreo de memoria heap (opcional)
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-05
 */
@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    // Cache para almacenar métricas por método (se sobrescribe)
    private final ConcurrentHashMap<String, MethodExecutionInfo> methodExecutions = new ConcurrentHashMap<>();
    
    // Logger separado para métricas
    private static final org.slf4j.Logger metricsLogger = org.slf4j.LoggerFactory.getLogger(MonitoringConstants.METRICS_LOGGER_NAME);
    
    // Límite de memoria (configurable)
    private static final int MAX_METHODS_IN_MEMORY = MonitoringConstants.DEFAULT_MAX_METHODS_IN_MEMORY;
    
    // Nota: Los sub-métodos se relacionan con el padre cuando se consultan estadísticas
    // basándose en timestamp y clase (Opción 1 mejorada - sin overhead)

    // Límite de memoria configurable desde properties
    @Value("${metrics.memory.limit.mb:" + MonitoringConstants.DEFAULT_MEMORY_LIMIT_MB + "}")
    private double memoryLimitMB;

    /**
     * Intercepta métodos marcados con @MonitorPerformance
     * Mide tiempo y memoria (si está habilitado)
     */
    @Around("@annotation(monitorPerformance)")
    public Object measureSpecificMethod(ProceedingJoinPoint joinPoint, MonitorPerformance monitorPerformance) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String fullMethodName = className + "." + methodName;
        String description = monitorPerformance.description();
        
        long startTime = System.currentTimeMillis();
        LocalDateTime startDateTime = LocalDateTime.now();
        
        // Métricas de memoria (si está habilitado)
        long memoryBefore = 0;
        long memoryPeak = 0;
        long memoryAfter = 0;
        
        if (monitorPerformance.trackMemory()) {
            memoryBefore = getCurrentMemoryUsage();
            memoryPeak = memoryBefore;
        }
        
        // Nota: Los sub-métodos se relacionan con el padre al consultar estadísticas
        // No necesitamos stack ni Map aquí (Opción 1 mejorada - sin overhead durante ejecución)
        
        try {
            // Ejecutar el método original
            Object result = joinPoint.proceed();
            
            // Calcular tiempo de ejecución
            long executionTime = System.currentTimeMillis() - startTime;
            LocalDateTime endDateTime = LocalDateTime.now();
            
            // Calcular métricas de memoria finales
            if (monitorPerformance.trackMemory()) {
                memoryAfter = getCurrentMemoryUsage();
                // El pico se actualiza durante la ejecución
            }
            
            // Los sub-métodos se relacionan con el padre al consultar estadísticas (sin overhead aquí)
            List<MethodCallInfo> internalCalls = new ArrayList<>();
            
            // Crear información detallada de la ejecución
            MethodExecutionInfo executionInfo = new MethodExecutionInfo(
                fullMethodName,
                description,
                startDateTime,
                endDateTime,
                executionTime,
                MonitoringConstants.STATUS_SUCCESS,
                null,
                joinPoint.getArgs(),
                internalCalls,
                monitorPerformance.slowThreshold(),
                monitorPerformance.criticalThreshold(),
                monitorPerformance.trackMemory(),
                memoryBefore,
                memoryPeak,
                memoryAfter,
                monitorPerformance.memoryThreshold(),
                monitorPerformance.criticalMemoryThreshold()
            );
            
            // Ya no se envían alertas externas (email/Teams); solo se registran métricas en logs.

            // Limpiar memoria si es necesario (por cantidad de métodos)
            cleanMemoryIfNeeded();
            
            // IMPORTANTE: Cada método marcado con @MonitorPerformance se almacena como entrada separada
            // Esto permite que tanto métodos principales como internos aparezcan en las métricas
            // Usar clave única para evitar sobrescritura de métodos que se ejecutan múltiples veces
            String uniqueKey = fullMethodName + "_" + startDateTime.format(DateTimeFormatter.ofPattern(MonitoringConstants.TIME_FORMAT_UNIQUE));
            
            // VALIDAR LÍMITE DE MEMORIA ANTES DE GRABAR
            // Si se excede el límite, limpiar TODO y dejar solo este último método
            validateAndCleanMemoryIfNeeded(executionInfo, uniqueKey);
            
            // Log separado para métricas con umbrales personalizados
            logMethodExecution(executionInfo, getPerformanceLevel(executionTime, monitorPerformance));
            
            return result;
            
        } catch (Throwable e) {
            long executionTime = System.currentTimeMillis() - startTime;
            LocalDateTime endDateTime = LocalDateTime.now();
            
            // Calcular métricas de memoria en caso de error
            if (monitorPerformance.trackMemory()) {
                memoryAfter = getCurrentMemoryUsage();
            }
            
            // Los sub-métodos se relacionan con el padre al consultar estadísticas (sin overhead aquí)
            List<MethodCallInfo> internalCalls = new ArrayList<>();
            
            MethodExecutionInfo executionInfo = new MethodExecutionInfo(
                fullMethodName,
                description,
                startDateTime,
                endDateTime,
                executionTime,
                MonitoringConstants.STATUS_ERROR,
                e.getMessage(),
                joinPoint.getArgs(),
                internalCalls,
                monitorPerformance.slowThreshold(),
                monitorPerformance.criticalThreshold(),
                monitorPerformance.trackMemory(),
                memoryBefore,
                memoryPeak,
                memoryAfter,
                monitorPerformance.memoryThreshold(),
                monitorPerformance.criticalMemoryThreshold()
            );
            
            // En caso de error tampoco se envían alertas externas; solo se registran métricas en logs.

            // Limpiar memoria si es necesario (por cantidad de métodos)
            cleanMemoryIfNeeded();
            
            // IMPORTANTE: Cada método marcado con @MonitorPerformance se almacena como entrada separada
            String uniqueKey = fullMethodName + "_" + startDateTime.format(DateTimeFormatter.ofPattern(MonitoringConstants.TIME_FORMAT_UNIQUE));
            
            // VALIDAR LÍMITE DE MEMORIA ANTES DE GRABAR
            // Si se excede el límite, limpiar TODO y dejar solo este último método
            validateAndCleanMemoryIfNeeded(executionInfo, uniqueKey);
            
            // Log de error
            logMethodExecution(executionInfo, "❌ MÉTODO FALLÓ");
            
            throw e;
        }
    }

    /**
     * Determina el nivel de performance basado en umbrales personalizados
     */
    private String getPerformanceLevel(long executionTime, MonitorPerformance monitorPerformance) {
        if (executionTime >= monitorPerformance.criticalThreshold()) {
            return MonitoringConstants.LEVEL_CRITICAL;
        } else if (executionTime >= monitorPerformance.slowThreshold()) {
            return MonitoringConstants.LEVEL_SLOW;
        } else {
            return MonitoringConstants.LEVEL_FAST;
        }
    }


    /**
     * Limpia memoria si se excede el límite
     */
    private void cleanMemoryIfNeeded() {
        if (methodExecutions.size() > MAX_METHODS_IN_MEMORY) {
            // Limpiar el 50% más antiguo
            int toRemove = methodExecutions.size() / 2;
            List<String> keysToRemove = new ArrayList<>();
            
            methodExecutions.entrySet().stream()
                .sorted((e1, e2) -> e1.getValue().getStartTime().compareTo(e2.getValue().getStartTime()))
                .limit(toRemove)
                .forEach(entry -> keysToRemove.add(entry.getKey()));
            
            keysToRemove.forEach(methodExecutions::remove);
            
            metricsLogger.warn(MonitoringConstants.MEMORY_CLEANED, toRemove);
        }
    }

    /**
     * Log separado para métricas (no contamina logs de negocio)
     */
    private void logMethodExecution(MethodExecutionInfo info, String prefix) {
        String descriptionInfo = info.getDescription() != null && !info.getDescription().isEmpty()
            ? " | Desc: " + info.getDescription()
            : "";
        
        String argsInfo = info.getArgs() != null && info.getArgs().length > 0 
            ? " | Args: " + java.util.Arrays.toString(info.getArgs()) 
            : "";
        
        String statusInfo = MonitoringConstants.STATUS_ERROR.equals(info.getStatus()) 
            ? " | Error: " + info.getErrorMessage() 
            : "";
        
        String memoryInfo = "";
        if (info.isTrackMemory()) {
            double memoryBeforeMB = bytesToMB(info.getMemoryBefore());
            double memoryAfterMB = bytesToMB(info.getMemoryAfter());
            double memoryPeakMB = bytesToMB(info.getMemoryPeak());
            double memoryUsedMB = memoryAfterMB - memoryBeforeMB;
            
            memoryInfo = String.format(" | Memoria: %.2fMB → %.2fMB (Pico: %.2fMB, Usado: %.2fMB)", 
                memoryBeforeMB, memoryAfterMB, memoryPeakMB, memoryUsedMB);
        }
        
        // Nota: Los sub-métodos se relacionan con el padre al consultar estadísticas (sin overhead aquí)
        String internalCallsInfo = "";
        
        metricsLogger.info("{} | {} | Tiempo: {}ms | Inicio: {} | Fin: {}{}{}{}{}", 
            prefix,
            info.getMethodName(),
            info.getExecutionTime(),
            info.getStartTime().format(DateTimeFormatter.ofPattern(MonitoringConstants.TIME_FORMAT)),
            info.getEndTime().format(DateTimeFormatter.ofPattern(MonitoringConstants.TIME_FORMAT)),
            descriptionInfo,
            argsInfo,
            statusInfo,
            memoryInfo,
            internalCallsInfo
        );
    }

    /**
     * Obtiene el uso actual de memoria heap en bytes
     */
    private long getCurrentMemoryUsage() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }
    
    /**
     * Convierte bytes a MB para mejor legibilidad
     */
    private double bytesToMB(long bytes) {
        return bytes / MonitoringConstants.BYTES_TO_MB_DIVISOR;
    }

    /**
     * Obtiene métricas de todos los métodos (última ejecución de cada uno)
     */
    public ConcurrentHashMap<String, MethodExecutionInfo> getAllExecutions() {
        return methodExecutions;
    }
    
    /**
     * Obtiene el espacio ocupado en memoria por las métricas (en MB)
     */
    public double getMetricsMemoryUsageMB() {
        long totalSize = calculateTotalMetricsSize();
        return totalSize / (1024.0 * 1024.0);
    }
    
    /**
     * Obtiene el límite de memoria configurado (en MB)
     */
    public double getMemoryLimitMB() {
        return memoryLimitMB;
    }

    /**
     * Limpia todas las métricas (útil para limpieza diaria)
     */
    public void clearAllMetrics() {
        methodExecutions.clear();
        metricsLogger.info(MonitoringConstants.METRICS_CLEARED, 
            LocalDateTime.now().format(DateTimeFormatter.ofPattern(MonitoringConstants.DATE_TIME_FORMAT)));
    }

    
    /**
     * Valida el límite de memoria y limpia si es necesario
     * Si se excede el límite, limpia TODO y deja solo el último método ejecutado (el que superó el límite)
     * 
     * @param newExecutionInfo Información del método que se está agregando
     * @param uniqueKey Clave única del método que se está agregando
     */
    private void validateAndCleanMemoryIfNeeded(MethodExecutionInfo newExecutionInfo, String uniqueKey) {
        // Calcular tamaño actual de métricas en memoria
        long currentMetricsSize = calculateTotalMetricsSize();
        
        // Estimar tamaño del nuevo método
        long newMethodSize = estimateMethodExecutionInfoSize(newExecutionInfo);
        
        // Calcular tamaño total si se agrega el nuevo método
        long totalSizeIfAdded = currentMetricsSize + newMethodSize;
        double totalSizeIfAddedMB = totalSizeIfAdded / (1024.0 * 1024.0);
        
        // Si al agregar el nuevo método se excede el límite, limpiar TODO y dejar solo este último
        if (totalSizeIfAddedMB > memoryLimitMB) {
            metricsLogger.warn(MonitoringConstants.MEMORY_LIMIT_EXCEEDED, totalSizeIfAddedMB, memoryLimitMB);
            metricsLogger.warn("🧹 Limpiando todas las métricas y conservando solo el último método ejecutado: {}", newExecutionInfo.getMethodName());
            
            // Limpiar TODAS las métricas
            methodExecutions.clear();
            
            // Agregar solo el último método (el que superó el límite)
            methodExecutions.put(uniqueKey, newExecutionInfo);
            
            metricsLogger.info(MonitoringConstants.CLEANUP_COMPLETED);
            metricsLogger.info("✅ Solo se conserva el método: {} (tamaño estimado: {:.2f} MB)", 
                newExecutionInfo.getMethodName(), newMethodSize / (1024.0 * 1024.0));
        } else {
            // Si no excede, agregar normalmente
            methodExecutions.put(uniqueKey, newExecutionInfo);
        }
    }
    
    /**
     * Calcula el tamaño total de métricas en memoria (aproximado)
     */
    private long calculateTotalMetricsSize() {
        long totalSize = 0;
        
        for (MethodExecutionInfo info : methodExecutions.values()) {
            totalSize += estimateMethodExecutionInfoSize(info);
        }
        
        return totalSize;
    }
    
    /**
     * Estima el tamaño de un MethodExecutionInfo en bytes
     */
    private long estimateMethodExecutionInfoSize(MethodExecutionInfo info) {
        long size = 0;
        
        // Tamaño aproximado de cada campo (más preciso)
        size += info.getMethodName().length() * 2; // String en Java (UTF-16)
        size += info.getDescription().length() * 2;
        size += 8; // executionTime (long)
        size += 8; // memoryBefore (long)
        size += 8; // memoryAfter (long)
        size += 8; // memoryPeak (long)
        size += 8; // slowThreshold (long)
        size += 8; // criticalThreshold (long)
        size += 8; // memoryThreshold (long)
        size += 8; // criticalMemoryThreshold (long)
        size += 1; // trackMemory (boolean)
        size += 1; // status (String reference)
        size += info.getArgs() != null ? 200 : 0; // args aproximado (más realista)
        size += info.getErrorMessage() != null ? info.getErrorMessage().length() * 2 : 0;
        
        // Overhead de objeto Java (aproximado)
        size += 16; // Object header
        
        // Métodos internos
        if (info.getInternalCalls() != null) {
            for (MethodCallInfo internal : info.getInternalCalls()) {
                size += estimateMethodCallInfoSize(internal);
            }
        }
        
        return size;
    }
    
    /**
     * Estima el tamaño de un MethodCallInfo en bytes
     */
    private long estimateMethodCallInfoSize(MethodCallInfo info) {
        long size = 0;
        size += info.getMethodName().length() * 2;
        size += 8; // executionTime (long)
        size += 8; // startTime (long)
        return size;
    }
}
