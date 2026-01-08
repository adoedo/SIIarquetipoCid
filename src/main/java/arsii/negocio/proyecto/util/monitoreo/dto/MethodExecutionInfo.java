package arsii.negocio.proyecto.util.monitoreo.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Información detallada de cada ejecución de método
 * Contiene métricas de tiempo, memoria y estado de ejecución
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-05
 */
public class MethodExecutionInfo {
    private final String methodName;
    private final String description;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final long executionTime;
    private final String status; // SUCCESS, ERROR
    private final String errorMessage;
    private final Object[] args;
    private final List<MethodCallInfo> internalCalls;
    private final long slowThreshold;
    private final long criticalThreshold;
    
    // Nuevos campos para métricas de memoria
    private final boolean trackMemory;
    private final long memoryBefore;
    private final long memoryPeak;
    private final long memoryAfter;
    private final long memoryThreshold;
    private final long criticalMemoryThreshold;

    public MethodExecutionInfo(String methodName, String description, LocalDateTime startTime, LocalDateTime endTime, 
                             long executionTime, String status, String errorMessage, Object[] args, 
                             List<MethodCallInfo> internalCalls, long slowThreshold, long criticalThreshold,
                             boolean trackMemory, long memoryBefore, long memoryPeak, long memoryAfter,
                             long memoryThreshold, long criticalMemoryThreshold) {
        this.methodName = methodName;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.executionTime = executionTime;
        this.status = status;
        this.errorMessage = errorMessage;
        this.args = args;
        this.internalCalls = internalCalls;
        this.slowThreshold = slowThreshold;
        this.criticalThreshold = criticalThreshold;
        this.trackMemory = trackMemory;
        this.memoryBefore = memoryBefore;
        this.memoryPeak = memoryPeak;
        this.memoryAfter = memoryAfter;
        this.memoryThreshold = memoryThreshold;
        this.criticalMemoryThreshold = criticalMemoryThreshold;
    }

    // Getters existentes
    public String getMethodName() { return methodName; }
    public String getDescription() { return description; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public long getExecutionTime() { return executionTime; }
    public String getStatus() { return status; }
    public String getErrorMessage() { return errorMessage; }
    public Object[] getArgs() { return args; }
    public List<MethodCallInfo> getInternalCalls() { return internalCalls; }
    public long getSlowThreshold() { return slowThreshold; }
    public long getCriticalThreshold() { return criticalThreshold; }
    
    // Nuevos getters para memoria
    public boolean isTrackMemory() { return trackMemory; }
    public long getMemoryBefore() { return memoryBefore; }
    public long getMemoryPeak() { return memoryPeak; }
    public long getMemoryAfter() { return memoryAfter; }
    public long getMemoryThreshold() { return memoryThreshold; }
    public long getCriticalMemoryThreshold() { return criticalMemoryThreshold; }
}

