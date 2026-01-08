package arsii.negocio.proyecto.util.manejoErrores.respuesta;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Estructura de datos para respuestas de error estandarizadas
 * Contiene información detallada sobre el error para el frontend
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponseData {
    
    /**
     * Nombre del método que falló
     */
    private String metodo;
    
    /**
     * Timestamp del error
     */
    private String timestamp;
    
    /**
     * Código específico del error
     */
    private String errorCode;
    
    /**
     * Detalles del error
     */
    private ErrorDetails errorDetails;
    
    /**
     * ID único para seguimiento del error
     */
    private String traceId;
    
    /**
     * Crea un ErrorResponseData con timestamp automático
     */
    public static ErrorResponseDataBuilder createBuilder(String metodo, String errorCode, ErrorDetails errorDetails, String traceId) {
        return ErrorResponseData.builder()
                .metodo(metodo)
                .timestamp(java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")))
                .errorCode(errorCode)
                .errorDetails(errorDetails)
                .traceId(traceId);
    }
}

