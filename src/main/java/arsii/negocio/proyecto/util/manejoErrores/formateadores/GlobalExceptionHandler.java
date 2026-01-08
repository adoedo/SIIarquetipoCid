package arsii.negocio.proyecto.util.manejoErrores.formateadores;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.RestClientException;

import arsii.negocio.proyecto.util.manejoErrores.formateadores.ErrorMappingService;
import arsii.negocio.proyecto.util.manejoErrores.identificadores.ErrorCodeGenerator;
import arsii.negocio.proyecto.util.manejoErrores.logger.TechnicalLogger;
import arsii.negocio.proyecto.util.manejoErrores.respuesta.SimpleResponse;
import arsii.negocio.proyecto.util.manejoErrores.respuesta.ExceptionResponse;
import lombok.extern.slf4j.Slf4j;

/**
 * Manejador global de excepciones
 * Centraliza el manejo de errores y proporciona respuestas estandarizadas
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-05
 */
@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    private ErrorCodeGenerator errorCodeGenerator;
    
    @Autowired
    private TechnicalLogger technicalLogger;
    
    @Autowired
    private ErrorMappingService errorMappingService;

    /**
     * Maneja errores de validaciÃ³n de datos - Respuesta simplificada para frontend
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<SimpleResponse> handleValidationException(MethodArgumentNotValidException ex) {
        String errorCode = errorCodeGenerator.generateErrorCode();
        String method = extractMethodName();
        
        // Crear mapa de errores por campo (dinÃ¡mico)
        Map<String, String> erroresPorCampo = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            erroresPorCampo.put(error.getField(), error.getDefaultMessage());
        });
        
        String errorMessage = "Error de validaciÃ³n";
        
        // Log tÃ©cnico (mantener para debugging interno)
        String traceId = technicalLogger.generateNewTraceId();
        String technicalMessage = "Error de validaciÃ³n: " + String.join(", ", 
            ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList()));
        technicalLogger.logTechnicalError(errorCode, method, "VALIDATION", ex, technicalMessage, traceId);
        
        // Respuesta simplificada para frontend con cÃ³digo de error y traceId
        SimpleResponse response = SimpleResponse.validationError(errorMessage, erroresPorCampo, errorCode, traceId);
        
        return ResponseEntity.badRequest().body(response);
    }

    /**
     * Maneja errores de servicios externos (Feign) - Respuesta simplificada para frontend
     */
    @ExceptionHandler({RestClientException.class, 
                      org.springframework.web.client.ResourceAccessException.class,
                      org.springframework.web.client.HttpClientErrorException.class,
                      org.springframework.web.client.HttpServerErrorException.class,
                      java.net.ConnectException.class,
                      java.net.SocketTimeoutException.class,
                      java.net.UnknownHostException.class})
    public ResponseEntity<ExceptionResponse> handleRestClientException(Exception ex) {
        String errorCode = errorCodeGenerator.generateErrorCode();
        String method = extractMethodName();
        String traceId = technicalLogger.generateNewTraceId();
        String errorMessage = "Error de conexiÃ³n externa";
        
        // Log tÃ©cnico con informaciÃ³n de Feign
        technicalLogger.logExternalServiceError(errorCode, method, "EXTERNAL_SERVICE", ex, errorMessage, traceId);
        
        // Respuesta simplificada para frontend con traceId
        ExceptionResponse response = ExceptionResponse.externalServiceError(errorMessage, method, errorCode, traceId);
        
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }

    /**
     * Maneja errores de argumentos ilegales - Respuesta simplificada para frontend
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ExceptionResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        String errorCode = errorCodeGenerator.generateErrorCode();
        String method = extractMethodName();
        String traceId = technicalLogger.generateNewTraceId();
        String errorMessage = "Error en los datos proporcionados";
        
        // Log tÃ©cnico (mantener para debugging interno)
        technicalLogger.logTechnicalError(errorCode, method, "BUSINESS", ex, errorMessage, traceId);
        
        // Respuesta simplificada para frontend con traceId
        ExceptionResponse response = ExceptionResponse.businessError(ex.getMessage(), method, errorCode, traceId);
        
        return ResponseEntity.badRequest().body(response);
    }

    /**
     * Maneja cualquier excepciÃ³n no capturada - Respuesta simplificada para frontend
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleGenericException(Exception ex) {
        String errorCode = errorCodeGenerator.generateErrorCode();
        String method = extractMethodName();
        String traceId = technicalLogger.generateNewTraceId();
        String errorMessage = "Error interno del sistema";
        
        // Usar ErrorMappingService para mejor clasificaciÃ³n automÃ¡tica
        var errorDetails = errorMappingService.mapAnyException(ex);
        String errorType = errorDetails.getCategoria() != null ? 
                          errorDetails.getCategoria().getCode() : "SYSTEM";
        
        // Log tÃ©cnico (mantener para debugging interno)
        technicalLogger.logTechnicalError(errorCode, method, errorType, ex, errorMessage, traceId);
        
        // Detectar tipo de error automÃ¡ticamente usando ErrorMappingService
        ExceptionResponse response;
        if (errorDetails.getCategoria() != null) {
            switch (errorDetails.getCategoria()) {
                case DATABASE:
                    response = ExceptionResponse.databaseError(errorMessage, method, errorCode, traceId);
                    break;
                case EXTERNAL:
                    response = ExceptionResponse.externalServiceError(errorMessage, method, errorCode, traceId);
                    break;
                case BUSINESS:
                    response = ExceptionResponse.businessError(errorMessage, method, errorCode, traceId);
                    break;
                default:
                    response = ExceptionResponse.systemError(errorMessage, method, errorCode, traceId);
                    break;
            }
        } else {
            // Fallback: detecciÃ³n manual si ErrorMappingService no clasificÃ³
            if (ex instanceof jakarta.persistence.PersistenceException || 
                ex.getCause() instanceof jakarta.persistence.PersistenceException ||
                (ex.getMessage() != null && (ex.getMessage().contains("SQL") || 
                 ex.getMessage().contains("database") || ex.getMessage().contains("ResultSet")))) {
                response = ExceptionResponse.databaseError(errorMessage, method, errorCode, traceId);
            } else {
                response = ExceptionResponse.systemError(errorMessage, method, errorCode, traceId);
            }
        }
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    /**
     * Extrae el nombre del método desde el stack trace
     */
    private String extractMethodName() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (StackTraceElement element : stackTrace) {
            if (element.getClassName().contains("arsii.negocio.proyecto") && 
                !element.getClassName().contains("GlobalExceptionHandler") &&
                !element.getClassName().contains("TechnicalLogger")) {
                return element.getClassName() + "." + element.getMethodName();
            }
        }
        return "unknown";
    }

}
