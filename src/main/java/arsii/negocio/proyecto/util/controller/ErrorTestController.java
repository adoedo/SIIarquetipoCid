package arsii.negocio.proyecto.util.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import arsii.negocio.proyecto.util.service.ErrorTestService;
import arsii.negocio.proyecto.util.manejoErrores.respuesta.SimpleResponse;

/**
 * Controller para probar el sistema de manejo de errores
 * Genera diferentes tipos de errores para validar las respuestas y logs
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@RestController
@RequestMapping("/api/errores")
public class ErrorTestController {
    
    @Autowired
    private ErrorTestService errorTestService;
    
    /**
     * Error 1: Query con tabla/columna inexistente
     * GET /api/errores/bd/tabla-inexistente
     * 
     * Genera un error de base de datos al intentar consultar una tabla que no existe
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/bd/tabla-inexistente")
    public ResponseEntity<SimpleResponse> errorTablaInexistente() {
        try {
            errorTestService.errorTablaColumnaInexistente();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", null));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    /**
     * Error 2: Error de tipo de dato o tamaño de campo
     * GET /api/errores/bd/tipo-dato-tamano
     * 
     * Genera un error al intentar insertar datos que exceden el tamaño permitido
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/bd/tipo-dato-tamano")
    public ResponseEntity<SimpleResponse> errorTipoDatoTamano() {
        try {
            errorTestService.errorTipoDatoOTamaño();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", null));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    /**
     * Error 3: Query con sintaxis SQL incorrecta
     * GET /api/errores/bd/sintaxis-incorrecta
     * 
     * Genera un error de sintaxis SQL al ejecutar una query mal formada
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/bd/sintaxis-incorrecta")
    public ResponseEntity<SimpleResponse> errorSintaxisIncorrecta() {
        try {
            errorTestService.errorSintaxisSQLIncorrecta();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", null));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    // ========================================
    // ERRORES DE SERVICIOS EXTERNOS (Feign)
    // ========================================
    
    /**
     * Error 1: URL mal puesta - Genera error 404
     * GET /api/errores/feign/url-mal-puesta
     * 
     * Intenta llamar a un endpoint que no existe
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/feign/url-mal-puesta")
    public ResponseEntity<SimpleResponse> errorUrlMalPuesta() {
        try {
            String resultado = errorTestService.errorUrlMalPuesta();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", resultado));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    /**
     * Error 2: Timeout - Servicio que no responde a tiempo
     * GET /api/errores/feign/timeout
     * 
     * Llama a un servicio que tarda 30 segundos, pero el timeout está en 2 segundos
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/feign/timeout")
    public ResponseEntity<SimpleResponse> errorTimeout() {
        try {
            String resultado = errorTestService.errorTimeout();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", resultado));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    /**
     * Error 3: Error 500 - Servicio que falla
     * GET /api/errores/feign/error-servidor
     * 
     * Llama a un servicio que siempre devuelve error 500
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/feign/error-servidor")
    public ResponseEntity<SimpleResponse> errorServidor() {
        try {
            String resultado = errorTestService.errorServidor();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", resultado));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    // ========================================
    // ERRORES DE FORMATO Y PARSEO
    // ========================================
    
    /**
     * Error 1: JSON mal formado - Error de parseo
     * GET /api/errores/formato/json-mal-formado
     * 
     * Intenta parsear un JSON inválido
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/formato/json-mal-formado")
    public ResponseEntity<SimpleResponse> errorJsonMalFormado() {
        try {
            errorTestService.errorJsonMalFormado();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", null));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    /**
     * Error 2: Formato de fecha inválido - Error de parseo
     * GET /api/errores/formato/fecha-invalida
     * 
     * Intenta parsear una fecha con formato incorrecto
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/formato/fecha-invalida")
    public ResponseEntity<SimpleResponse> errorFormatoFechaInvalida() {
        try {
            errorTestService.errorFormatoFechaInvalido();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", null));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    /**
     * Error 3: Número inválido - Error de formato
     * GET /api/errores/formato/numero-invalido
     * 
     * Intenta convertir un string que no es número a número
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/formato/numero-invalido")
    public ResponseEntity<SimpleResponse> errorNumeroInvalido() {
        try {
            errorTestService.errorNumeroInvalido();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", null));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    // ========================================
    // ERRORES DEL SISTEMA (Null, Arrays, etc.)
    // ========================================
    
    /**
     * Error 1: NullPointerException - Acceso a objeto null
     * GET /api/errores/sistema/null-pointer
     * 
     * Intenta acceder a un método/propiedad de un objeto null
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/sistema/null-pointer")
    public ResponseEntity<SimpleResponse> errorNullPointer() {
        try {
            errorTestService.errorNullPointer();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", null));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    /**
     * Error 2: ArrayIndexOutOfBoundsException - Índice fuera de rango
     * GET /api/errores/sistema/array-index-out-of-bounds
     * 
     * Intenta acceder a un índice que no existe en un array
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/sistema/array-index-out-of-bounds")
    public ResponseEntity<SimpleResponse> errorArrayIndexOutOfBounds() {
        try {
            errorTestService.errorArrayIndexOutOfBounds();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", null));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    /**
     * Error 3: IndexOutOfBoundsException - Índice fuera de rango en lista
     * GET /api/errores/sistema/index-out-of-bounds
     * 
     * Intenta acceder a un índice que no existe en una lista
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/sistema/index-out-of-bounds")
    public ResponseEntity<SimpleResponse> errorIndexOutOfBounds() {
        try {
            errorTestService.errorIndexOutOfBounds();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", null));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
    
    /**
     * Error 4: ClassCastException - Conversión de tipo incorrecta
     * GET /api/errores/sistema/class-cast
     * 
     * Intenta hacer un cast a un tipo incompatible
     * 
     * @return Error response estandarizada
     */
    @GetMapping("/sistema/class-cast")
    public ResponseEntity<SimpleResponse> errorClassCast() {
        try {
            errorTestService.errorClassCast();
            return ResponseEntity.ok(SimpleResponse.success("Operación exitosa", null));
        } catch (Exception e) {
            // El GlobalExceptionHandler capturará esta excepción
            throw e;
        }
    }
}

