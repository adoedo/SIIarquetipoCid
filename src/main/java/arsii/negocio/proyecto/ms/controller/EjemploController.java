package arsii.negocio.proyecto.ms.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import arsii.negocio.proyecto.ms.dto.EjemploTo;
import arsii.negocio.proyecto.util.manejoErrores.respuesta.SimpleResponse;
import arsii.negocio.proyecto.ms.service.EjemploService;

import lombok.extern.slf4j.Slf4j;

/**
 * Controller de ejemplo
 * Muestra cómo crear endpoints REST con queries complejas usando @Query
 * 
 * NOTA: No necesita try-catch porque el GlobalExceptionHandler captura automáticamente
 * todas las excepciones y las formatea con SimpleResponse o ExceptionResponse
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Slf4j
@RestController
@RequestMapping("/api/ejemplo")
public class EjemploController {
	
	@Autowired
	private EjemploService ejemploService;
	
	/**
	 * GET - Buscar productos con bajo stock (query compleja con @Query)
	 * GET /api/ejemplo/productos/bajo-stock
	 * 
	 * Ejemplo de query compleja que busca productos con stock menor al 10% del promedio
	 */
	@GetMapping("/productos/bajo-stock")
	public ResponseEntity<SimpleResponse> buscarProductosConBajoStock() {
		log.info("Inicio buscarProductosConBajoStock...");
		List<EjemploTo> productos = ejemploService.buscarProductosConBajoStock();
		return ResponseEntity.ok(SimpleResponse.success("Productos con bajo stock obtenidos exitosamente", productos));
	}
	
	/**
	 * GET - Buscar productos caros por categoría (query compleja con @Query)
	 * GET /api/ejemplo/productos/caros?categoria=ELECTRONICA
	 * 
	 * Ejemplo de query compleja que busca productos con precio mayor al promedio de su categoría
	 */
	@GetMapping("/productos/caros")
	public ResponseEntity<SimpleResponse> buscarProductosCarosPorCategoria(@RequestParam String categoria) {
		log.info("Inicio buscarProductosCarosPorCategoria con categoría: {}", categoria);
		List<EjemploTo> productos = ejemploService.buscarProductosCarosPorCategoria(categoria);
		return ResponseEntity.ok(SimpleResponse.success("Productos caros obtenidos exitosamente", productos));
	}
	
	/**
	 * GET - Procesamiento completo con monitoreo (método padre con submétodos)
	 * GET /api/ejemplo/procesamiento-completo?iteraciones=5
	 * 
	 * Ejemplo de método monitoreado que:
	 * - Hace un loop simple
	 * - Llama a BD (submétodo monitoreado)
	 * - Llama a servicio externo (submétodo monitoreado)
	 * 
	 * @param iteraciones Número de iteraciones del loop (default: 3)
	 * @return Resultados del procesamiento
	 */
	@GetMapping("/procesamiento-completo")
	public ResponseEntity<SimpleResponse> procesamientoCompletoConMonitoreo(
			@RequestParam(defaultValue = "3") int iteraciones) {
		log.info("Inicio procesamientoCompletoConMonitoreo con {} iteraciones", iteraciones);
		Map<String, Object> resultados = ejemploService.procesamientoCompletoConMonitoreo(iteraciones);
		return ResponseEntity.ok(SimpleResponse.success("Procesamiento completo finalizado", resultados));
	}
}
