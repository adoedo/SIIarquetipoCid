package arsii.negocio.proyecto.util.monitoreo.dto;

import java.time.LocalDateTime;

/**
 * Información de cada llamada de método interno
 * Utilizada para rastrear llamadas anidadas durante la ejecución
 * Incluye métricas de memoria para identificar qué submétodo consume más recursos
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-05
 */
public class MethodCallInfo {
    private final String methodName;
    private final long startTime;
    private final LocalDateTime startDateTime;
    private long executionTime;
    private LocalDateTime endDateTime;
    private boolean finished = false;
    
    // Métricas de memoria para identificar consumo por submétodo
    private long memoryBefore = 0;
    private long memoryAfter = 0;
    private long memoryUsed = 0;
    private boolean trackMemory = false;

    public MethodCallInfo(String methodName, long startTime, LocalDateTime startDateTime) {
        this.methodName = methodName;
        this.startTime = startTime;
        this.startDateTime = startDateTime;
    }
    
    /**
     * Constructor con tracking de memoria
     */
    public MethodCallInfo(String methodName, long startTime, LocalDateTime startDateTime, long memoryBefore) {
        this.methodName = methodName;
        this.startTime = startTime;
        this.startDateTime = startDateTime;
        this.memoryBefore = memoryBefore;
        this.trackMemory = true;
    }

    public void finish(long executionTime, LocalDateTime endDateTime) {
        this.executionTime = executionTime;
        this.endDateTime = endDateTime;
        this.finished = true;
    }
    
    /**
     * Finaliza con métricas de memoria
     */
    public void finish(long executionTime, LocalDateTime endDateTime, long memoryAfter) {
        this.executionTime = executionTime;
        this.endDateTime = endDateTime;
        this.memoryAfter = memoryAfter;
        if (trackMemory && memoryAfter > 0) {
            this.memoryUsed = memoryAfter - memoryBefore;
        }
        this.finished = true;
    }

    public String getMethodName() { return methodName; }
    public long getExecutionTime() { return executionTime; }
    public LocalDateTime getStartDateTime() { return startDateTime; }
    public LocalDateTime getEndDateTime() { return endDateTime; }
    public boolean isFinished() { return finished; }
    
    // Getters para memoria
    public long getMemoryBefore() { return memoryBefore; }
    public long getMemoryAfter() { return memoryAfter; }
    public long getMemoryUsed() { return memoryUsed; }
    public boolean isTrackMemory() { return trackMemory; }
    
    /**
     * Obtiene el uso de memoria en MB
     */
    public double getMemoryUsedMB() {
        return memoryUsed / (1024.0 * 1024.0);
    }
}

