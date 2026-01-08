package arsii.negocio.proyecto.util.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import arsii.negocio.proyecto.util.client.ErrorTestFeignClient;
import arsii.negocio.proyecto.util.entity.Usuario;
import arsii.negocio.proyecto.util.repository.ErrorTestRepository;
import arsii.negocio.proyecto.util.repository.UsuarioRepository;

/**
 * Servicio para pruebas de errores de base de datos y servicios externos
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Service
@Transactional
public class ErrorTestService {
    
    @Autowired
    private ErrorTestRepository errorTestRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private ErrorTestFeignClient errorTestFeignClient;
    
    /**
     * Error 1: Query con tabla/columna inexistente
     * Intenta consultar una tabla que no existe
     * 
     * @throws Exception Error de tabla/columna inexistente
     */
    public void errorTablaColumnaInexistente() {
        // Intentar consultar una tabla que no existe
        errorTestRepository.consultarTablaInexistente();
    }
    
    /**
     * Error 2: Error de tipo de dato o tamaño de campo
     * Intenta insertar datos que exceden el tamaño permitido
     * El email tiene límite de 100 caracteres, intentamos insertar uno más largo
     * 
     * @throws DataIntegrityViolationException Error de integridad de datos
     */
    public void errorTipoDatoOTamaño() {
        Usuario usuario = new Usuario();
        usuario.setNombre("Usuario Test");
        // Intentar establecer un email muy largo que exceda el límite de 100 caracteres
        usuario.setEmail("este_es_un_email_muy_largo_que_excede_el_limite_de_cien_caracteres_establecido_en_la_tabla_usuarios_para_el_campo_email_que_solo_permite_100_caracteres@example.com");
        usuario.setActivo(true);
        
        // Esto generará un error de tamaño de campo
        usuarioRepository.save(usuario);
    }
    
    /**
     * Error 3: Query con sintaxis SQL incorrecta
     * Query mal formada con sintaxis incorrecta (SELECT FROM sin especificar columnas)
     * 
     * @throws Exception Error de sintaxis SQL
     */
    public void errorSintaxisSQLIncorrecta() {
        // Query con sintaxis incorrecta (SELECT FROM sin columnas)
        errorTestRepository.consultarConSintaxisIncorrecta();
    }
    
    // ========================================
    // ERRORES DE SERVICIOS EXTERNOS (Feign)
    // ========================================
    
    /**
     * Error 1: URL mal puesta - Genera error 404
     * Intenta llamar a un endpoint que no existe
     * 
     * @throws Exception Error 404 - Not Found
     */
    public String errorUrlMalPuesta() {
        // Intenta llamar a un endpoint que no existe (404)
        return errorTestFeignClient.errorUrlMalPuesta();
    }
    
    /**
     * Error 2: Timeout - Servicio que no responde a tiempo
     * Llama a un endpoint que tarda 30 segundos, pero el timeout está configurado en 2 segundos
     * 
     * @throws Exception Error de timeout
     */
    public String errorTimeout() {
        // Llama a /delay/30 que tarda 30 segundos, pero timeout es 2 segundos
        return errorTestFeignClient.errorTimeout();
    }
    
    /**
     * Error 3: Error 500 - Servicio que falla con error interno del servidor
     * Llama a un endpoint que siempre devuelve error 500
     * 
     * @throws Exception Error 500 - Internal Server Error
     */
    public String errorServidor() {
        // Llama a /status/500 que siempre devuelve error 500
        return errorTestFeignClient.errorServidor();
    }
    
    // ========================================
    // ERRORES DE FORMATO Y PARSEO
    // ========================================
    
    /**
     * Error 1: JSON mal formado - Error de parseo
     * Intenta parsear un JSON inválido
     * 
     * @throws Exception Error de parseo JSON
     */
    public void errorJsonMalFormado() {
        try {
            // JSON mal formado (falta una llave de cierre)
            String jsonMalFormado = "{\"nombre\":\"Juan\",\"email\":\"juan@example.com\"";
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            mapper.readValue(jsonMalFormado, java.util.Map.class);
        } catch (Exception e) {
            throw new RuntimeException("Error al parsear JSON mal formado: " + e.getMessage(), e);
        }
    }
    
    /**
     * Error 2: Formato de fecha inválido - Error de parseo
     * Intenta parsear una fecha con formato incorrecto
     * 
     * @throws Exception Error de parseo de fecha
     */
    public void errorFormatoFechaInvalido() {
        try {
            // Intentar parsear una fecha con formato incorrecto
            String fechaInvalida = "32/13/2025"; // Fecha inválida
            java.text.SimpleDateFormat format = new java.text.SimpleDateFormat("dd/MM/yyyy");
            format.setLenient(false); // No permitir fechas inválidas
            format.parse(fechaInvalida);
        } catch (Exception e) {
            throw new RuntimeException("Error al parsear fecha con formato inválido: " + e.getMessage(), e);
        }
    }
    
    /**
     * Error 3: Número inválido - Error de formato
     * Intenta convertir un string que no es número a número
     * 
     * @throws Exception Error de formato numérico
     */
    public void errorNumeroInvalido() {
        try {
            // Intentar convertir un string que no es número
            String noEsNumero = "abc123";
            Integer.parseInt(noEsNumero);
        } catch (Exception e) {
            throw new RuntimeException("Error al convertir número inválido: " + e.getMessage(), e);
        }
    }
    
    // ========================================
    // ERRORES DEL SISTEMA (Null, Arrays, etc.)
    // ========================================
    
    /**
     * Error 1: NullPointerException - Acceso a objeto null
     * Intenta acceder a un método/propiedad de un objeto null
     * 
     * @throws NullPointerException Error de objeto null
     */
    public void errorNullPointer() {
        Usuario usuario = null;
        // Intentar acceder a una propiedad de un objeto null
        String nombre = usuario.getNombre(); // NullPointerException
    }
    
    /**
     * Error 2: ArrayIndexOutOfBoundsException - Índice fuera de rango
     * Intenta acceder a un índice que no existe en un array
     * 
     * @throws ArrayIndexOutOfBoundsException Error de índice fuera de rango
     */
    public void errorArrayIndexOutOfBounds() {
        int[] numeros = {1, 2, 3, 4, 5};
        // Intentar acceder a un índice que no existe
        int valor = numeros[10]; // ArrayIndexOutOfBoundsException
    }
    
    /**
     * Error 3: IndexOutOfBoundsException - Índice fuera de rango en lista
     * Intenta acceder a un índice que no existe en una lista
     * 
     * @throws IndexOutOfBoundsException Error de índice fuera de rango
     */
    public void errorIndexOutOfBounds() {
        java.util.List<String> lista = new java.util.ArrayList<>();
        lista.add("Elemento 1");
        lista.add("Elemento 2");
        // Intentar acceder a un índice que no existe
        String elemento = lista.get(10); // IndexOutOfBoundsException
    }
    
    /**
     * Error 4: ClassCastException - Conversión de tipo incorrecta
     * Intenta hacer un cast a un tipo incompatible
     * 
     * @throws ClassCastException Error de conversión de tipo
     */
    public void errorClassCast() {
        Object obj = "Soy un String";
        // Intentar hacer cast a un tipo incompatible
        Integer numero = (Integer) obj; // ClassCastException
    }
}

