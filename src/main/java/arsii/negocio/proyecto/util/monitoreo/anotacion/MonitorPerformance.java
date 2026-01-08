package arsii.negocio.proyecto.util.monitoreo.anotacion;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Anotación para monitorear performance de métodos específicos
 * 
 * Uso:
 * @MonitorPerformance(description = "Método complejo de búsqueda")
 * public List<ActividadEfectuada> buscarActividadesComplejas() {
 *     // Método que queremos monitorear
 * }
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-05
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface MonitorPerformance {
    
    /**
     * Descripción del método para identificación
     */
    String description() default "";
    
    /**
     * Si debe rastrear llamadas internas
     */
    boolean trackInternalCalls() default true;
    
    /**
     * Umbral de tiempo para considerar el método como lento (ms)
     */
    long slowThreshold() default 100;
    
    /**
     * Umbral de tiempo para considerar el método como crítico (ms)
     */
    long criticalThreshold() default 1000;
    
    /**
     * Si debe rastrear el uso de memoria heap
     */
    boolean trackMemory() default false;
    
    /**
     * Umbral en MB para considerar el uso de memoria como alto
     */
    long memoryThreshold() default 100;
    
    /**
     * Umbral en MB para considerar el uso de memoria como crítico
     */
    long criticalMemoryThreshold() default 500;
}

