package arsii.negocio.proyecto.util.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import arsii.negocio.proyecto.util.manejoErrores.respuesta.SimpleResponse;
import arsii.negocio.proyecto.util.service.MonitoreoService;

/**
 * Controller para pruebas de monitoreo de performance y memoria
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@RestController
@RequestMapping("/api/monitoreo")
public class MonitoreoController {
    
    @Autowired
    private MonitoreoService monitoreoService;
    
    /**
     * Servicio 1: Consulta simple a BD
     * GET /api/monitoreo/consulta-bd-simple
     * 
     * Monitorea tiempo y memoria de una consulta simple a la base de datos
     * 
     * @return Respuesta con resultado de la consulta
     */
    @GetMapping("/consulta-bd-simple")
    public ResponseEntity<SimpleResponse> consultarUsuariosSimple() {
        SimpleResponse response = monitoreoService.consultarUsuariosSimple();
        return ResponseEntity.ok(response);
    }
    
    /**
     * Servicio 2: Consulta a BD + Servicio externo con demora
     * GET /api/monitoreo/consulta-bd-servicio-externo
     * 
     * Consulta BD y llama a servicio externo con delay para aumentar tiempo de ejecución
     * 
     * @return Respuesta con resultado del proceso
     */
    @GetMapping("/consulta-bd-servicio-externo")
    public ResponseEntity<SimpleResponse> consultarBdYServicioExterno() {
        SimpleResponse response = monitoreoService.consultarBdYServicioExterno();
        return ResponseEntity.ok(response);
    }
    
    /**
     * Servicio 3: Procesamiento pesado - Alto consumo de memoria
     * GET /api/monitoreo/procesamiento-pesado
     * 
     * Procesa datos pesados que consumen aproximadamente 50MB de memoria
     * 
     * @return Respuesta con resultado del procesamiento
     */
    @GetMapping("/procesamiento-pesado")
    public ResponseEntity<SimpleResponse> procesarDatosPesados() {
        SimpleResponse response = monitoreoService.procesarDatosPesados();
        return ResponseEntity.ok(response);
    }
    
    /**
     * Servicio 4: Servicio padre con múltiples submétodos monitoreados
     * GET /api/monitoreo/servicio-padre-submetodos
     * 
     * Ejecuta un servicio padre que llama a 3 submétodos monitoreados:
     * 1. Consulta a BD
     * 2. Llamada a servicio externo
     * 3. Procesamiento complejo
     * 
     * Todos los métodos (padre e hijos) aparecerán en las estadísticas de performance
     * 
     * @return Respuesta con resultado del servicio padre
     */
    @GetMapping("/servicio-padre-submetodos")
    public ResponseEntity<SimpleResponse> servicioPadreConSubmetodos() {
        SimpleResponse response = monitoreoService.servicioPadreConSubmetodos();
        return ResponseEntity.ok(response);
    }
    
    /**
     * Servicio 5: Ver estadísticas de performance
     * GET /api/monitoreo/estadisticas-performance
     * 
     * Devuelve estadísticas completas de todos los servicios monitoreados:
     * - Tiempo de ejecución
     * - Consumo de memoria
     * - Estado de cada método
     * - Umbrales configurados
     * 
     * @return Respuesta con estadísticas de performance
     */
    @GetMapping("/estadisticas-performance")
    public ResponseEntity<SimpleResponse> verEstadisticasPerformance() {
        SimpleResponse response = monitoreoService.verEstadisticasPerformance();
        return ResponseEntity.ok(response);
    }
    
    /**
     * Servicio 5: Limpiar métricas de performance
     * GET /api/monitoreo/limpiar-metricas
     * 
     * Limpia todas las métricas almacenadas de performance
     * 
     * @return Respuesta con resultado de la limpieza
     */
    @GetMapping("/limpiar-metricas")
    public ResponseEntity<SimpleResponse> limpiarMetricas() {
        SimpleResponse response = monitoreoService.limpiarMetricas();
        return ResponseEntity.ok(response);
    }
}

