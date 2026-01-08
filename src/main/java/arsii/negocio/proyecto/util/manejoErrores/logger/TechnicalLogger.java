package arsii.negocio.proyecto.util.manejoErrores.logger;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;

import org.springframework.stereotype.Component;

import arsii.negocio.proyecto.util.comun.contexto.FeignRequestContext;
import lombok.extern.slf4j.Slf4j;

/**
 * Logger técnico para errores con información detallada
 * Incluye CURL para servicios externos
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-05
 */
@Component
@Slf4j
public class TechnicalLogger {
    
    /**
     * Log de error técnico general
     */
    public void logTechnicalError(String errorCode, String method, String errorType, 
                                 Exception exception, String userMessage) {
        logTechnicalError(errorCode, method, errorType, exception, userMessage, null);
    }
    
    /**
     * Log de error técnico general con traceId
     */
    public void logTechnicalError(String errorCode, String method, String errorType, 
                                 Exception exception, String userMessage, String traceId) {
        
        String stackTrace = getStackTrace(exception);
        String fieldErrors = extractFieldErrors(exception);
        if (traceId == null || traceId.isEmpty()) {
            traceId = generateTraceId();
        }
        String realError = extractRealError(exception);
        String context = generateContext(errorType, exception);
        String contextualInfo = generateContextualInfo(errorType, exception, method);
        String errorLocation = extractErrorLocation(exception);
        
        // Construir el mensaje de log dinámicamente
        StringBuilder logMessage = new StringBuilder();
        logMessage.append("ðŸ” ERROR TÉCNICO DETECTADO\n");
        logMessage.append("ðŸ“‹ Código Error: {}\n");
        logMessage.append("ðŸ“ Método: {}\n");
        logMessage.append("ðŸ·ï¸ Tipo: {}\n");
        logMessage.append("ðŸ’¬ Error: {}\n");
        logMessage.append("ðŸŽ¯ Contexto: {}\n");
        
        // Agregar ubicación del error de forma destacada
        if (errorLocation != null && !errorLocation.isEmpty()) {
            logMessage.append("ðŸ“ Ubicación Error: {}\n");
        }
        
        // Agregar información contextual solo si existe
        if (contextualInfo != null && !contextualInfo.isEmpty()) {
            logMessage.append("{}\n");
        }
        
        logMessage.append("ðŸ”§ Stack Trace: {}\n");
        
        // Agregar campos faltantes solo si existen
        if (fieldErrors != null && !fieldErrors.isEmpty() && !fieldErrors.equals("N/A")) {
            logMessage.append("ðŸ“Š Campos Faltantes: {}\n");
        }
        
        logMessage.append("ðŸ”— Trace ID: {}");
        
        // Construir los parámetros dinámicamente
        if (errorLocation != null && !errorLocation.isEmpty()) {
            if (contextualInfo != null && !contextualInfo.isEmpty() && 
                fieldErrors != null && !fieldErrors.isEmpty() && !fieldErrors.equals("N/A")) {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         errorLocation, contextualInfo, stackTrace, fieldErrors, traceId);
            } else if (contextualInfo != null && !contextualInfo.isEmpty()) {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         errorLocation, contextualInfo, stackTrace, traceId);
            } else if (fieldErrors != null && !fieldErrors.isEmpty() && !fieldErrors.equals("N/A")) {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         errorLocation, stackTrace, fieldErrors, traceId);
            } else {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         errorLocation, stackTrace, traceId);
            }
        } else {
            if (contextualInfo != null && !contextualInfo.isEmpty() && 
                fieldErrors != null && !fieldErrors.isEmpty() && !fieldErrors.equals("N/A")) {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         contextualInfo, stackTrace, fieldErrors, traceId);
            } else if (contextualInfo != null && !contextualInfo.isEmpty()) {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         contextualInfo, stackTrace, traceId);
            } else if (fieldErrors != null && !fieldErrors.isEmpty() && !fieldErrors.equals("N/A")) {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         stackTrace, fieldErrors, traceId);
            } else {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         stackTrace, traceId);
            }
        }
    }
    
    /**
     * Log de error técnico para servicios externos (con CURL)
     */
    public void logExternalServiceError(String errorCode, String method, String errorType, 
                                       Exception exception, String userMessage) {
        logExternalServiceError(errorCode, method, errorType, exception, userMessage, null);
    }
    
    /**
     * Log de error técnico para servicios externos (con CURL) con traceId
     */
    public void logExternalServiceError(String errorCode, String method, String errorType, 
                                       Exception exception, String userMessage, String traceId) {
        
        String stackTrace = getStackTrace(exception);
        String fieldErrors = extractFieldErrors(exception);
        if (traceId == null || traceId.isEmpty()) {
            traceId = generateTraceId();
        }
        String realError = extractRealError(exception);
        String context = generateContext(errorType, exception);
        String errorLocation = extractErrorLocation(exception);
        
        // Obtener información de Feign
        String url = FeignRequestContext.getCurrentUrl();
        String data = FeignRequestContext.getCurrentData();
        String httpMethod = FeignRequestContext.getCurrentMethod();
        
        String curlInfo = "ðŸŒ CURL INFO: ";
        if (url != null && !url.isEmpty()) {
            // Generar CURL real que se pueda copiar y pegar
            String httpMethodName = httpMethod != null ? httpMethod : "GET";
            curlInfo += String.format("curl --location --request %s '%s'", httpMethodName, url);
            
            // Agregar datos si existen (para POST, PUT, etc.)
            if (data != null && !data.isEmpty()) {
                curlInfo += String.format(" --data '%s'", data);
            }
        } else {
            curlInfo += "NO CAPTURADO";
        }
        
        // Construir el mensaje de log dinámicamente
        StringBuilder logMessage = new StringBuilder();
        logMessage.append("ðŸ” ERROR DE SERVICIO EXTERNO\n");
        logMessage.append("ðŸ“‹ Código Error: {}\n");
        logMessage.append("ðŸ“ Método: {}\n");
        logMessage.append("ðŸ·ï¸ Tipo: {}\n");
        logMessage.append("ðŸ’¬ Error: {}\n");
        logMessage.append("ðŸŽ¯ Contexto: {}\n");
        logMessage.append("{}\n"); // CURL INFO siempre se muestra
        
        // Agregar ubicación del error de forma destacada
        if (errorLocation != null && !errorLocation.isEmpty()) {
            logMessage.append("ðŸ“ Ubicación Error: {}\n");
        }
        
        logMessage.append("ðŸ”§ Stack Trace: {}\n");
        
        // Agregar campos faltantes solo si existen
        if (fieldErrors != null && !fieldErrors.isEmpty() && !fieldErrors.equals("N/A")) {
            logMessage.append("ðŸ“Š Campos Faltantes: {}\n");
        }
        
        logMessage.append("ðŸ”— Trace ID: {}");
        
        // Construir los parámetros dinámicamente
        if (errorLocation != null && !errorLocation.isEmpty()) {
            if (fieldErrors != null && !fieldErrors.isEmpty() && !fieldErrors.equals("N/A")) {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         curlInfo, errorLocation, stackTrace, fieldErrors, traceId);
            } else {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         curlInfo, errorLocation, stackTrace, traceId);
            }
        } else {
            if (fieldErrors != null && !fieldErrors.isEmpty() && !fieldErrors.equals("N/A")) {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         curlInfo, stackTrace, fieldErrors, traceId);
            } else {
                log.error(logMessage.toString(), errorCode, method, errorType, realError, context, 
                         curlInfo, stackTrace, traceId);
            }
        }
        
        // Limpiar contexto
        FeignRequestContext.clear();
    }
    
    /**
     * Extrae el stack trace como string (solo líneas relevantes)
     */
    private String getStackTrace(Exception exception) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        
        // Imprimir la excepción principal
        pw.println(exception.getClass().getSimpleName() + ": " + exception.getMessage());
        
        // Filtrar solo las líneas relevantes del stack trace
        StackTraceElement[] stackTrace = exception.getStackTrace();
        int relevantLines = 0;
        int maxRelevantLines = 10; // MÃ¡ximo 10 líneas relevantes
        
        for (StackTraceElement element : stackTrace) {
            String className = element.getClassName();
            
            // Solo mostrar líneas de nuestro código o librerÃ­as importantes
            if (isRelevantStackTraceElement(className)) {
                pw.println("\t at " + element.toString());
                relevantLines++;
                
                if (relevantLines >= maxRelevantLines) {
                    pw.println("\t ... (más líneas omitidas)");
                    break;
                }
            }
        }
        
        // Si no hay líneas relevantes, mostrar las primeras 5
        if (relevantLines == 0) {
            for (int i = 0; i < Math.min(5, stackTrace.length); i++) {
                pw.println("\t at " + stackTrace[i].toString());
            }
            if (stackTrace.length > 5) {
                pw.println("\t ... (más líneas omitidas)");
            }
        }
        
        pw.close();
        return sw.toString();
    }
    
    /**
     * Determina si un elemento del stack trace es relevante para debugging
     */
    private boolean isRelevantStackTraceElement(String className) {
        return className.startsWith("comun.util") || // Nuestro código
               className.startsWith("org.springframework.web") || // Spring Web
               className.startsWith("org.springframework.data") || // Spring Data
               className.startsWith("org.hibernate") || // Hibernate
               className.startsWith("java.sql") || // JDBC
               className.startsWith("oracle.jdbc") || // Oracle Driver
               className.startsWith("com.fasterxml.jackson") || // Jackson
               className.startsWith("feign") || // Feign
               className.startsWith("org.springframework.web.client") || // RestTemplate
               className.startsWith("javax.persistence") || // JPA
               className.startsWith("java.lang.reflect") || // Reflection
               className.startsWith("java.util.concurrent") || // Concurrency
               className.startsWith("java.lang.Thread"); // Threading
    }
    
    /**
     * Extrae la ubicaciÃ³n del error (clase, método, lÃ­nea) del stack trace
     * Busca la primera lÃ­nea relevante de nuestro código
     */
    private String extractErrorLocation(Exception exception) {
        StackTraceElement[] stackTrace = exception.getStackTrace();
        
        if (stackTrace == null || stackTrace.length == 0) {
            return null;
        }
        
        // Buscar la primera lÃ­nea de nuestro código
        for (StackTraceElement element : stackTrace) {
            String className = element.getClassName();
            
            // Solo considerar nuestro código, no librerÃ­as ni frameworks
            if (className.startsWith("comun.util") && 
                !className.contains("$$FastClassBySpringCGLIB$$") &&
                !className.contains("$$EnhancerBySpringCGLIB$$")) {
                
                // Extraer nombre simple de la clase
                String simpleClassName = className.substring(className.lastIndexOf('.') + 1);
                String methodName = element.getMethodName();
                int lineNumber = element.getLineNumber();
                
                // Formato: Clase.metodo:linea
                return String.format("%s.%s:%d", simpleClassName, methodName, lineNumber);
            }
        }
        
        // Si no encontramos nuestro código, usar la primera lÃ­nea del stack trace
        StackTraceElement firstElement = stackTrace[0];
        String className = firstElement.getClassName();
        String simpleClassName = className.substring(className.lastIndexOf('.') + 1);
        String methodName = firstElement.getMethodName();
        int lineNumber = firstElement.getLineNumber();
        
        return String.format("%s.%s:%d", simpleClassName, methodName, lineNumber);
    }
    
    /**
     * Extrae errores de campos de validación
     */
    private String extractFieldErrors(Exception exception) {
        if (exception instanceof org.springframework.web.bind.MethodArgumentNotValidException) {
            org.springframework.web.bind.MethodArgumentNotValidException validationEx = 
                (org.springframework.web.bind.MethodArgumentNotValidException) exception;
            
            List<String> errors = validationEx.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(java.util.stream.Collectors.toList());
            
            return String.join(", ", errors);
        }
        return "N/A";
    }
    
    /**
     * Genera un trace ID único
     */
    private String generateTraceId() {
        return java.util.UUID.randomUUID().toString();
    }
    
    /**
     * Genera un trace ID único (método público para uso externo)
     */
    public String generateNewTraceId() {
        return generateTraceId();
    }
    
    /**
     * Extrae el error real de la excepción (mensaje más específico)
     */
    private String extractRealError(Exception exception) {
        // Buscar el mensaje más específico en toda la cadena de excepciones
        Throwable cause = exception;
        String bestError = null;
        int priority = 0; // Mayor nÃºmero = mayor prioridad
        
        while (cause != null) {
            String message = cause.getMessage();
            if (message != null && !message.isEmpty()) {
                int currentPriority = getErrorPriority(message);
                
                // Si encontramos un error de mayor prioridad, guardarlo
                if (currentPriority > priority) {
                    priority = currentPriority;
                    bestError = message;
                }
            }
            cause = cause.getCause();
        }
        
        // Si encontramos un error específico, usarlo; sino usar el mensaje principal
        return bestError != null ? bestError : 
               (exception.getMessage() != null ? exception.getMessage() : "Error desconocido");
    }
    
    /**
     * Asigna prioridad a los mensajes de error (mayor nÃºmero = mayor prioridad)
     */
    private int getErrorPriority(String message) {
        if (message.contains("ORA-")) {
            return 100; // MÃ¡xima prioridad para errores Oracle
        } else if (message.contains("SQL") && message.contains("Exception")) {
            return 80; // Alta prioridad para errores SQL
        } else if (message.contains("Connection") || message.contains("Timeout")) {
            return 70; // Prioridad alta para errores de conexiÃ³n
        } else if (message.contains("could not extract ResultSet")) {
            return 60; // Prioridad media para errores genÃ©ricos de ResultSet
        } else if (message.contains("Exception")) {
            return 50; // Prioridad media para otras excepciones
        } else {
            return 10; // Prioridad baja para mensajes genÃ©ricos
        }
    }
    
    /**
     * Genera contexto explicativo según el tipo de error
     */
    private String generateContext(String errorType, Exception exception) {
        // Primero obtener el error real para hacer un contexto más específico
        String realError = extractRealError(exception);
        
        // Contexto específico basado en el error real
        if (realError != null) {
            if (realError.contains("ORA-00942")) {
                return "Error al consultar tabla inexistente";
            } else if (realError.contains("ORA-00904")) {
                return "Error en columna inexistente";
            } else if (realError.contains("ORA-01722")) {
                return "Error de conversión de datos";
            } else if (realError.contains("ORA-00001")) {
                return "Error de restricción única";
            } else if (realError.contains("ORA-01400")) {
                return "Error de campo obligatorio";
            } else if (realError.contains("ORA-")) {
                return "Error específico de Oracle";
            } else if (realError.contains("Connection") || realError.contains("Timeout")) {
                return "Error de conexiÃ³n a base de datos";
            } else if (realError.contains("could not extract ResultSet")) {
                return "Error en consulta SQL";
            }
        }
        
        // Contexto genÃ©rico basado en el tipo de error
        switch (errorType) {
            case "BASE_DATOS":
            case "SYSTEM":
                return "Error interno del sistema";
            case "EXTERNAL_SERVICE":
                return "Error al conectar con servicio externo";
            case "BUSINESS":
                return "Error en validación de datos";
            case "VALIDATION":
                return "Error en validación de campos";
            default:
                return "Error interno del sistema";
        }
    }
    
    /**
     * Genera información contextual especÃ­fica según el tipo de error
     */
    private String generateContextualInfo(String errorType, Exception exception, String method) {
        switch (errorType) {
            case "BASE_DATOS":
            case "SYSTEM":
                return generateDatabaseContext(exception, method);
            case "EXTERNAL_SERVICE":
                return generateExternalServiceContext(exception, method);
            case "BUSINESS":
                return generateBusinessContext(exception, method);
            case "VALIDATION":
                return generateValidationContext(exception, method);
            default:
                return generateGenericContext(exception, method);
        }
    }
    
    /**
     * Genera contexto específico para errores de base de datos
     */
    private String generateDatabaseContext(Exception exception, String method) {
        String realError = extractRealError(exception);
        
        if (realError != null) {
            // ERRORES DE SINTAXIS
            if (realError.contains("ORA-00936")) {
                return "ðŸ—„ï¸ Consulta SQL: SELECT FROM SCT_ACTIVIDAD (falta expresión)";
            } else if (realError.contains("ORA-00933")) {
                return "ðŸ—„ï¸ Consulta SQL: Comando SQL no terminado correctamente";
            } else if (realError.contains("ORA-00907")) {
                return "ðŸ—„ï¸ Consulta SQL: Falta paréntesis derecho";
            } else if (realError.contains("ORA-00920")) {
                return "ðŸ—„ï¸ Consulta SQL: Operador relacional no válido";
            }
            
            // ERRORES DE OBJETOS
            else if (realError.contains("ORA-00942")) {
                return "ðŸ—„ï¸ Consulta SQL: SELECT * FROM TABLA_QUE_NO_EXISTE";
            } else if (realError.contains("ORA-00904")) {
                return "ðŸ—„ï¸ Consulta SQL: Error en columna inexistente";
            } else if (realError.contains("ORA-00913")) {
                return "ðŸ—„ï¸ Consulta SQL: Demasiados valores en INSERT/UPDATE";
            } else if (realError.contains("ORA-00947")) {
                return "ðŸ—„ï¸ Consulta SQL: No hay suficientes valores";
            }
            
            // ERRORES DE DATOS
            else if (realError.contains("ORA-01722")) {
                return "ðŸ—„ï¸ Consulta SQL: Error de conversión de datos";
            } else if (realError.contains("ORA-01400")) {
                return "ðŸ—„ï¸ Consulta SQL: No se puede insertar NULL";
            } else if (realError.contains("ORA-00001")) {
                return "ðŸ—„ï¸ Consulta SQL: RestricciÃ³n Ãºnica violada";
            } else if (realError.contains("ORA-01438")) {
                return "ðŸ—„ï¸ Consulta SQL: Valor mayor que la precisión especificada";
            }
            
            // ERRORES DE CONEXIÓN
            else if (realError.contains("ORA-12541")) {
                return "ðŸ—„ï¸ Conexión BD: TNS no listener";
            } else if (realError.contains("ORA-12514")) {
                return "ðŸ—„ï¸ Conexión BD: Listener no reconoce el servicio";
            } else if (realError.contains("ORA-12535")) {
                return "ðŸ—„ï¸ Conexión BD: Timeout en operaciÃ³n TNS";
            }
            
            // ERRORES GENÉRICOS DE CONEXIÓN
            else if (realError.contains("Connection")) {
                return "ðŸ—„ï¸ Conexión BD: Error de conexiÃ³n a base de datos";
            } else if (realError.contains("Timeout")) {
                return "ðŸ—„ï¸ Conexión BD: Timeout en consulta";
            }
            
            // CUALQUIER OTRO ERROR ORA
            else if (realError.contains("ORA-")) {
                return "ðŸ—„ï¸ Consulta SQL: Error específico de Oracle";
            }
        }
        
        // Si es un método de prueba de BD pero no hay error específico
        if (method != null && method.contains("testDb")) {
            return "ðŸ—„ï¸ Consulta SQL: Error en consulta de prueba";
        }
        
        return null; // No mostrar información contextual si no es especÃ­fica
    }
    
    /**
     * Genera contexto específico para errores de servicios externos
     */
    private String generateExternalServiceContext(Exception exception, String method) {
        // La información de CURL ya se maneja en logExternalServiceError
        return null;
    }
    
    /**
     * Genera contexto específico para errores de lógica de negocio
     */
    private String generateBusinessContext(Exception exception, String method) {
        if (method != null && method.contains("test")) {
            return "ðŸ“ Datos de prueba: Error en lógica de validación";
        }
        return null;
    }
    
    /**
     * Genera contexto específico para errores de validación
     */
    private String generateValidationContext(Exception exception, String method) {
        if (method != null && method.contains("validacion")) {
            return "ðŸ“ Datos recibidos: Error en validación de campos";
        }
        return null;
    }
    
    /**
     * Genera contexto genÃ©rico para otros tipos de errores
     */
    private String generateGenericContext(Exception exception, String method) {
        if (method != null && method.contains("parseo")) {
            return "ðŸ“ Datos recibidos: Error en parseo de datos";
        } else if (method != null && method.contains("archivo")) {
            return "ðŸ“ Archivo: Error al procesar archivo";
        }
        return null;
    }
    
}
