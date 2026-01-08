package arsii.negocio.proyecto.util.manejoErrores.respuesta;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Respuesta simplificada para el frontend
 * Estructura más fácil de manejar en JavaScript/Vue.js
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-05
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimpleResponse {
    
    private boolean exito;
    private String mensaje;
    private Object datos;
    private Map<String, String> errores; // Solo para errores de validación
    private String codigoError; // Código único de error para correlación con logs
    private String traceId; // ID único para correlación con logs
    
    /**
     * Respuesta exitosa
     */
    public static SimpleResponse success(String mensaje, Object datos) {
        return SimpleResponse.builder()
                .exito(true)
                .mensaje(mensaje)
                .datos(datos)
                .build();
    }
    
    /**
     * Respuesta exitosa sin datos
     */
    public static SimpleResponse success(String mensaje) {
        return SimpleResponse.builder()
                .exito(true)
                .mensaje(mensaje)
                .build();
    }
    
    /**
     * Error de validación con errores por campo
     */
    public static SimpleResponse validationError(String mensaje, Map<String, String> errores) {
        return validationError(mensaje, errores, null, null);
    }
    
    /**
     * Error de validación con errores por campo, código de error y traceId
     */
    public static SimpleResponse validationError(String mensaje, Map<String, String> errores, String codigoError, String traceId) {
        return SimpleResponse.builder()
                .exito(false)
                .mensaje(mensaje)
                .errores(errores)
                .codigoError(codigoError)
                .traceId(traceId)
                .build();
    }
    
    /**
     * Error general sin errores específicos por campo
     */
    public static SimpleResponse error(String mensaje) {
        return SimpleResponse.builder()
                .exito(false)
                .mensaje(mensaje)
                .build();
    }
}

