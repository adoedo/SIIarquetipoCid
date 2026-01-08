package arsii.negocio.proyecto.util.manejoErrores.respuesta;

import java.util.HashMap;
import java.util.Map;

import arsii.negocio.proyecto.util.manejoErrores.identificadores.ErrorCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Detalles de error para respuestas estandarizadas
 * Contiene información específica sobre el error ocurrido
 * Incluye mensajes técnicos y amigables para el usuario
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorDetails {
    
    /**
     * Categoría del error
     */
    private ErrorCategory categoria;
    
    /**
     * Código específico del error
     */
    private String codigo;
    
    /**
     * Mensaje técnico para debugging y logs
     */
    private String mensajeTecnico;
    
    /**
     * Mensaje amigable para mostrar al usuario
     */
    private String mensajeUsuario;
    
    /**
     * Nivel de severidad del error
     */
    private String severidad; // LOW, MEDIUM, HIGH, CRITICAL
    
    /**
     * Información adicional del error
     */
    private Map<String, Object> metadata;
    
    /**
     * Constructor simplificado
     */
    public ErrorDetails(ErrorCategory categoria, String codigo, String mensajeTecnico, String mensajeUsuario, String severidad) {
        this.categoria = categoria;
        this.codigo = codigo;
        this.mensajeTecnico = mensajeTecnico;
        this.mensajeUsuario = mensajeUsuario;
        this.severidad = severidad;
        this.metadata = new HashMap<>();
    }
    
    /**
     * Agrega metadata adicional al error
     */
    public ErrorDetails addMetadata(String key, Object value) {
        if (this.metadata == null) {
            this.metadata = new HashMap<>();
        }
        this.metadata.put(key, value);
        return this;
    }
    
    /**
     * Obtiene metadata por clave
     */
    public Object getMetadata(String key) {
        return this.metadata != null ? this.metadata.get(key) : null;
    }
    
    /**
     * Verifica si tiene metadata
     */
    public boolean hasMetadata() {
        return this.metadata != null && !this.metadata.isEmpty();
    }
    
    /**
     * Crea un ErrorDetails para errores de validación
     */
    public static ErrorDetails validationError(String codigo, String mensajeTecnico) {
        return ErrorDetails.builder()
                .categoria(ErrorCategory.VALIDATION)
                .codigo(codigo)
                .mensajeTecnico(mensajeTecnico)
                .mensajeUsuario("Error en los datos enviados: " + mensajeTecnico)
                .severidad("MEDIUM")
                .build();
    }
    
    /**
     * Crea un ErrorDetails para errores de base de datos
     */
    public static ErrorDetails databaseError(String codigo, String mensajeTecnico) {
        return ErrorDetails.builder()
                .categoria(ErrorCategory.DATABASE)
                .codigo(codigo)
                .mensajeTecnico(mensajeTecnico)
                .mensajeUsuario("Error en el sistema: Los datos no se pueden procesar en este momento")
                .severidad("HIGH")
                .build();
    }
    
    /**
     * Crea un ErrorDetails para errores de servicios externos
     */
    public static ErrorDetails externalServiceError(String codigo, String mensajeTecnico) {
        return ErrorDetails.builder()
                .categoria(ErrorCategory.EXTERNAL)
                .codigo(codigo)
                .mensajeTecnico(mensajeTecnico)
                .mensajeUsuario("El servicio está temporalmente no disponible")
                .severidad("MEDIUM")
                .build();
    }
    
    /**
     * Crea un ErrorDetails para errores de parseo
     */
    public static ErrorDetails parseError(String codigo, String mensajeTecnico) {
        return ErrorDetails.builder()
                .categoria(ErrorCategory.PARSE)
                .codigo(codigo)
                .mensajeTecnico(mensajeTecnico)
                .mensajeUsuario("Error en el formato de los datos enviados")
                .severidad("MEDIUM")
                .build();
    }
    
    /**
     * Crea un ErrorDetails para errores de negocio
     */
    public static ErrorDetails businessError(String codigo, String mensajeTecnico) {
        return ErrorDetails.builder()
                .categoria(ErrorCategory.BUSINESS)
                .codigo(codigo)
                .mensajeTecnico(mensajeTecnico)
                .mensajeUsuario("Error en la operación: " + mensajeTecnico)
                .severidad("MEDIUM")
                .build();
    }
    
    /**
     * Crea un ErrorDetails para errores del sistema
     */
    public static ErrorDetails systemError(String codigo, String mensajeTecnico) {
        return ErrorDetails.builder()
                .categoria(ErrorCategory.SYSTEM)
                .codigo(codigo)
                .mensajeTecnico(mensajeTecnico)
                .mensajeUsuario("Error interno del sistema")
                .severidad("HIGH")
                .build();
    }
}

