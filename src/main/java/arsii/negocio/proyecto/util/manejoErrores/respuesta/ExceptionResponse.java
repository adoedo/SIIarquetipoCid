package arsii.negocio.proyecto.util.manejoErrores.respuesta;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Respuesta simplificada para errores de excepción en el frontend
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
public class ExceptionResponse {
    
    private boolean exito;
    private String mensaje;
    private String metodo;
    private String errorCode;
    private String tipo;
    private String detalle;
    private String traceId; // ID único para correlación con logs
    
    /**
     * Error de base de datos
     */
    public static ExceptionResponse databaseError(String mensaje, String metodo, String errorCode) {
        return databaseError(mensaje, metodo, errorCode, null);
    }
    
    /**
     * Error de base de datos con traceId
     */
    public static ExceptionResponse databaseError(String mensaje, String metodo, String errorCode, String traceId) {
        return ExceptionResponse.builder()
                .exito(false)
                .mensaje(mensaje)
                .metodo(metodo)
                .errorCode(errorCode)
                .tipo("BASE_DATOS")
                .detalle("El servicio tuvo un problema interno con la base de datos")
                .traceId(traceId)
                .build();
    }
    
    /**
     * Error de servicio externo
     */
    public static ExceptionResponse externalServiceError(String mensaje, String metodo, String errorCode) {
        return externalServiceError(mensaje, metodo, errorCode, null);
    }
    
    /**
     * Error de servicio externo con traceId
     */
    public static ExceptionResponse externalServiceError(String mensaje, String metodo, String errorCode, String traceId) {
        return ExceptionResponse.builder()
                .exito(false)
                .mensaje(mensaje)
                .metodo(metodo)
                .errorCode(errorCode)
                .tipo("SERVICIO_EXTERNO")
                .detalle("El servicio externo no está disponible")
                .traceId(traceId)
                .build();
    }
    
    /**
     * Error de lógica de negocio
     */
    public static ExceptionResponse businessError(String mensaje, String metodo, String errorCode) {
        return businessError(mensaje, metodo, errorCode, null);
    }
    
    /**
     * Error de lógica de negocio con traceId
     */
    public static ExceptionResponse businessError(String mensaje, String metodo, String errorCode, String traceId) {
        return ExceptionResponse.builder()
                .exito(false)
                .mensaje(mensaje)
                .metodo(metodo)
                .errorCode(errorCode)
                .tipo("LOGICA_NEGOCIO")
                .detalle("Error en la lógica del servicio")
                .traceId(traceId)
                .build();
    }
    
    /**
     * Error del sistema
     */
    public static ExceptionResponse systemError(String mensaje, String metodo, String errorCode) {
        return systemError(mensaje, metodo, errorCode, null);
    }
    
    /**
     * Error del sistema con traceId
     */
    public static ExceptionResponse systemError(String mensaje, String metodo, String errorCode, String traceId) {
        return ExceptionResponse.builder()
                .exito(false)
                .mensaje(mensaje)
                .metodo(metodo)
                .errorCode(errorCode)
                .tipo("SISTEMA")
                .detalle("Error interno del sistema")
                .traceId(traceId)
                .build();
    }
}

