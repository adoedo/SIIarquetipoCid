package arsii.negocio.proyecto.util.manejoErrores.recomendaciones;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import arsii.negocio.proyecto.util.manejoErrores.identificadores.ErrorCodes;

/**
 * Proveedor de recomendaciones para programadores basado en el tipo de error
 * Proporciona sugerencias específicas para ayudar en el debugging
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-15
 */
@Component
public class ErrorRecommendationProvider {
    
    /**
     * Obtiene recomendaciones para un error específico basado en el código de error
     * @param errorCode Código de error (de ErrorCodes)
     * @param errorMessage Mensaje de error original (para contexto adicional)
     * @return Lista de recomendaciones para el programador
     */
    public List<String> getRecommendations(String errorCode, String errorMessage) {
        List<String> recommendations = new ArrayList<>();
        
        if (errorCode == null) {
            return getGenericRecommendations();
        }
        
        // BASE DE DATOS
        if (errorCode.equals(ErrorCodes.DB_UNIQUE_VIOLATION)) {
            recommendations.add("Verificar que el dato enviado no exista previamente en la base de datos");
            recommendations.add("Revisar la lógica de validación antes de insertar/actualizar");
            recommendations.add("Considerar usar UPDATE en lugar de INSERT si el registro puede existir");
            if (errorMessage != null && errorMessage.contains("constraint")) {
                recommendations.add("Revisar el constraint mencionado en el mensaje de error");
            }
        } else if (errorCode.equals(ErrorCodes.DB_FOREIGN_KEY_VIOLATION)) {
            recommendations.add("Verificar que el registro referenciado exista en la tabla padre");
            recommendations.add("Revisar la integridad referencial de los datos antes de insertar");
            recommendations.add("Validar que los IDs foráneos sean válidos");
        } else if (errorCode.equals(ErrorCodes.DB_CONSTRAINT_VIOLATION)) {
            recommendations.add("Revisar las restricciones de la tabla (CHECK, NOT NULL, etc.)");
            recommendations.add("Validar que los datos cumplan con las reglas de negocio de la BD");
            recommendations.add("Verificar que no se esté intentando insertar NULL en campos obligatorios");
        } else if (errorCode.equals(ErrorCodes.DB_NOT_FOUND)) {
            recommendations.add("Verificar que la tabla o vista mencionada exista en el schema");
            recommendations.add("Revisar el nombre de la tabla en la consulta SQL");
            recommendations.add("Validar que el schema esté correctamente configurado");
        } else if (errorCode.equals(ErrorCodes.DB_TIMEOUT)) {
            recommendations.add("Revisar la conectividad con la base de datos (host, puerto, credenciales)");
            recommendations.add("Verificar el pool de conexiones (HikariCP) y sus timeouts");
            recommendations.add("Considerar optimizar la consulta SQL si es muy lenta");
            recommendations.add("Revisar la carga del servidor de base de datos");
        } else if (errorCode.equals(ErrorCodes.DB_DEADLOCK)) {
            recommendations.add("Revisar el orden de bloqueo de tablas en transacciones concurrentes");
            recommendations.add("Considerar reducir el tiempo de transacciones");
            recommendations.add("Verificar si hay múltiples transacciones accediendo a las mismas filas");
        } else if (errorCode.equals(ErrorCodes.DB_CONNECTION_ERROR)) {
            recommendations.add("Verificar que el servidor de base de datos esté disponible");
            recommendations.add("Revisar la configuración de conexión (URL, usuario, contraseña)");
            recommendations.add("Validar conectividad de red y firewall");
            recommendations.add("Revisar el pool de conexiones (HikariCP) en application.properties");
        }
        
        // SERVICIOS EXTERNOS
        else if (errorCode.equals(ErrorCodes.EXTERNAL_SERVICE_TIMEOUT)) {
            recommendations.add("Verificar que el servicio externo esté disponible y respondiendo");
            recommendations.add("Revisar los timeouts configurados en el cliente HTTP (Feign/RestTemplate)");
            recommendations.add("Considerar implementar retry con backoff exponencial");
            recommendations.add("Revisar la carga del servicio externo");
        } else if (errorCode.equals(ErrorCodes.EXTERNAL_SERVICE_DOWN) || 
                   errorCode.equals(ErrorCodes.CONNECTION_REFUSED)) {
            recommendations.add("Verificar que el servicio externo esté disponible en la URL configurada");
            recommendations.add("Revisar conectividad de red y firewall");
            recommendations.add("Validar que el host y puerto sean correctos");
            recommendations.add("Contactar al equipo responsable del servicio externo si el problema persiste");
        } else if (errorCode.equals(ErrorCodes.EXTERNAL_SERVICE_UNAVAILABLE)) {
            recommendations.add("El servicio externo está temporalmente no disponible (503)");
            recommendations.add("Implementar retry con backoff exponencial");
            recommendations.add("Contactar al equipo responsable del servicio externo");
        } else if (errorCode.equals(ErrorCodes.EXTERNAL_SERVICE_NOT_FOUND)) {
            recommendations.add("Verificar que la URL del endpoint sea correcta (404)");
            recommendations.add("Revisar la configuración del cliente Feign/RestTemplate");
            recommendations.add("Validar que el servicio externo tenga el endpoint disponible");
        } else if (errorCode.equals(ErrorCodes.EXTERNAL_SERVICE_UNAUTHORIZED)) {
            recommendations.add("Revisar las credenciales de autenticación (token, API key, etc.)");
            recommendations.add("Verificar que el token no haya expirado");
            recommendations.add("Validar la configuración de autenticación del servicio externo");
        } else if (errorCode.equals(ErrorCodes.EXTERNAL_SERVICE_FORBIDDEN)) {
            recommendations.add("Verificar los permisos del usuario/token para acceder al recurso");
            recommendations.add("Revisar la configuración de autorización del servicio externo");
            recommendations.add("Contactar al administrador del servicio externo para validar permisos");
        } else if (errorCode.equals(ErrorCodes.EXTERNAL_SERVICE_BAD_REQUEST)) {
            recommendations.add("Revisar el formato y contenido del request enviado al servicio externo");
            recommendations.add("Validar que los parámetros requeridos estén presentes");
            recommendations.add("Verificar el Content-Type y formato del body (JSON, XML, etc.)");
        } else if (errorCode.equals(ErrorCodes.DNS_RESOLUTION_ERROR)) {
            recommendations.add("Verificar que el nombre del host sea correcto y resuelva a una IP");
            recommendations.add("Revisar la configuración DNS del servidor");
            recommendations.add("Validar conectividad de red");
        }
        
        // PARSEO
        else if (errorCode.equals(ErrorCodes.INVALID_JSON)) {
            recommendations.add("Revisar el formato JSON del request/response");
            recommendations.add("Validar que el JSON esté bien formado (comas, llaves, corchetes)");
            recommendations.add("Usar un validador JSON online para verificar el formato");
            recommendations.add("Revisar el Content-Type del request (debe ser application/json)");
        } else if (errorCode.equals(ErrorCodes.INVALID_XML)) {
            recommendations.add("Revisar el formato XML del request/response");
            recommendations.add("Validar que el XML esté bien formado (tags cerrados, caracteres especiales)");
            recommendations.add("Verificar el Content-Type del request");
        } else if (errorCode.equals(ErrorCodes.PARSE_ERROR)) {
            recommendations.add("Revisar el formato de los datos recibidos");
            recommendations.add("Validar que el tipo de dato coincida con lo esperado");
            recommendations.add("Verificar el Content-Type y encoding (UTF-8)");
        }
        
        // VALIDACIÓN
        else if (errorCode.equals(ErrorCodes.VALIDATION_ERROR) || 
                 errorCode.equals(ErrorCodes.INVALID_ARGUMENT)) {
            recommendations.add("Revisar los campos que fallaron la validación en el mensaje de error");
            recommendations.add("Validar que los datos cumplan con las anotaciones Bean Validation (@NotNull, @Size, etc.)");
            recommendations.add("Verificar las reglas de negocio antes de procesar los datos");
        }
        
        // SISTEMA
        else if (errorCode.equals(ErrorCodes.NULL_POINTER)) {
            recommendations.add("Revisar el código en la línea mencionada del stack trace");
            recommendations.add("Validar que los objetos no sean null antes de acceder a sus métodos/propiedades");
            recommendations.add("Considerar usar Optional o validaciones explícitas de null");
            recommendations.add("Revisar listas/colecciones que se recorren sin validar null");
        } else if (errorCode.equals(ErrorCodes.ARRAY_INDEX_OUT_OF_BOUNDS)) {
            recommendations.add("Validar que el índice esté dentro del rango del array/lista");
            recommendations.add("Revisar bucles que acceden a elementos por índice");
            recommendations.add("Considerar usar iteradores o validar el tamaño antes de acceder");
        } else if (errorCode.equals(ErrorCodes.CLASS_CAST)) {
            recommendations.add("Revisar las conversiones de tipo en el código");
            recommendations.add("Validar el tipo real del objeto antes de hacer cast");
            recommendations.add("Considerar usar instanceof antes de hacer conversiones");
        } else if (errorCode.equals(ErrorCodes.MEMORY_ERROR)) {
            recommendations.add("Revisar estructuras de datos muy grandes o colecciones sin límite");
            recommendations.add("Validar que no haya memory leaks (referencias no liberadas)");
            recommendations.add("Considerar procesar datos en lotes en lugar de cargar todo en memoria");
            recommendations.add("Revisar la configuración de memoria JVM (heap size)");
        } else if (errorCode.equals(ErrorCodes.STACK_OVERFLOW)) {
            recommendations.add("Revisar métodos recursivos que no tienen condición de salida");
            recommendations.add("Validar que la recursión tenga un límite máximo");
            recommendations.add("Considerar usar iteración en lugar de recursión si es posible");
        }
        
        // NEGOCIO
        else if (errorCode.equals(ErrorCodes.BUSINESS_LOGIC_ERROR) || 
                 errorCode.equals(ErrorCodes.INVALID_STATE)) {
            recommendations.add("Revisar la lógica de negocio que validó el estado");
            recommendations.add("Validar que los datos cumplan con las reglas de negocio");
            recommendations.add("Verificar el flujo de estados permitidos");
        } else if (errorCode.equals(ErrorCodes.DUPLICATE_ENTRY)) {
            recommendations.add("Verificar que el registro no exista antes de intentar crearlo");
            recommendations.add("Revisar la lógica de validación de duplicados");
        } else if (errorCode.equals(ErrorCodes.RESOURCE_NOT_FOUND)) {
            recommendations.add("Verificar que el recurso exista antes de intentar accederlo");
            recommendations.add("Revisar la lógica de búsqueda/consulta");
        }
        
        // CONFIGURACIÓN
        else if (errorCode.equals(ErrorCodes.CONFIGURATION_ERROR) || 
                 errorCode.equals(ErrorCodes.MISSING_CONFIGURATION)) {
            recommendations.add("Revisar el archivo application.properties o variables de entorno");
            recommendations.add("Validar que todas las propiedades requeridas estén configuradas");
            recommendations.add("Verificar que los valores de configuración sean válidos");
        }
        
        // CACHE
        else if (errorCode.equals(ErrorCodes.CACHE_ERROR) || 
                 errorCode.equals(ErrorCodes.CACHE_CONNECTION_ERROR)) {
            recommendations.add("Verificar que el servidor de cache esté disponible");
            recommendations.add("Revisar la configuración de conexión al cache");
            recommendations.add("Validar conectividad de red con el servidor de cache");
        }
        
        // Si no hay recomendaciones específicas, devolver genéricas
        if (recommendations.isEmpty()) {
            return getGenericRecommendations();
        }
        
        return recommendations;
    }
    
    /**
     * Recomendaciones genéricas para errores no categorizados
     */
    private List<String> getGenericRecommendations() {
        List<String> recommendations = new ArrayList<>();
        recommendations.add("Revisar el stack trace completo para identificar la causa raíz");
        recommendations.add("Validar que los datos de entrada sean correctos");
        recommendations.add("Revisar los logs anteriores para encontrar patrones similares");
        recommendations.add("Reproducir el error en ambiente de desarrollo para debugging");
        recommendations.add("Contactar al equipo de desarrollo si el problema persiste");
        return recommendations;
    }
}

