package arsii.negocio.proyecto.ms.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import arsii.negocio.proyecto.ms.cliente.ClienteNegocio;
import arsii.negocio.proyecto.ms.dto.EjemploTo;
import arsii.negocio.proyecto.ms.entity.EjemploServiceEntity;
import arsii.negocio.proyecto.util.mapeoGenerico.GenericMapper;
import arsii.negocio.proyecto.util.monitoreo.anotacion.MonitorPerformance;
import arsii.negocio.proyecto.ms.repository.EjemploRepository;

import lombok.extern.slf4j.Slf4j;

/**
 * Implementación del servicio de ejemplo
 * Muestra cómo implementar queries complejas con @Query usando JPA
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Slf4j
@Service
@Transactional
public class EjemploServiceImpl implements EjemploService {

    @Autowired
    private EjemploRepository ejemploRepository;
    
    @Autowired
    private ClienteNegocio clienteNegocio;
    
    @Autowired
    @Lazy
    private EjemploServiceImpl self; // Para poder llamar a métodos con monitoreo
    
    /**
     * Mapea Entity a DTO
     */
    private EjemploTo mapToDto(EjemploServiceEntity entity) {
        return GenericMapper.map(entity, EjemploTo.class);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EjemploTo> buscarProductosConBajoStock() {
        log.info("Buscando productos con bajo stock (query compleja)");
        
        try {
            // Ejemplo de query compleja con @Query
            List<EjemploServiceEntity> entities = ejemploRepository.findProductosConBajoStock();
            return entities.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error al buscar productos con bajo stock: {}", e.getMessage());
            throw e; // Re-lanzar para que GlobalExceptionHandler lo capture
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EjemploTo> buscarProductosCarosPorCategoria(String categoria) {
        log.info("Buscando productos caros por categoría: {} (query compleja)", categoria);
        
        try {
            // Ejemplo de query compleja con @Query y subquery
            List<EjemploServiceEntity> entities = ejemploRepository.findProductosCarosPorCategoria(categoria);
            return entities.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error al buscar productos caros por categoría {}: {}", categoria, e.getMessage());
            throw e; // Re-lanzar para que GlobalExceptionHandler lo capture
        }
    }
    
    /**
     * Método padre para prueba de monitoreo
     * Hace un loop, llama a BD y servicio externo, todo monitoreado
     * 
     * @param iteraciones Número de iteraciones del loop
     * @return Map con resultados
     */
    @MonitorPerformance(
        description = "Método padre: Procesamiento con loop, BD y servicio externo",
        trackMemory = true,
        trackInternalCalls = true,
        slowThreshold = 500,
        criticalThreshold = 5000,
        memoryThreshold = 10,
        criticalMemoryThreshold = 50
    )
    @Transactional(readOnly = true)
    public Map<String, Object> procesamientoCompletoConMonitoreo(int iteraciones) {
        log.info("Iniciando procesamiento completo con {} iteraciones", iteraciones);
        
        Map<String, Object> resultados = new HashMap<>();
        List<String> datosProcesados = new ArrayList<>();
        int totalConsultasBD = 0;
        int totalLlamadasServicio = 0;
        
        try {
            // Loop simple que itera varias veces
            for (int i = 0; i < iteraciones; i++) {
                log.debug("Iteración {} de {}", i + 1, iteraciones);
                
                // Submétodo 1: Consulta a BD (monitoreado)
                try {
                    List<EjemploServiceEntity> productos = self.consultarProductosDesdeSubmetodo();
                    totalConsultasBD++;
                    datosProcesados.add("Iteración " + (i + 1) + ": " + productos.size() + " productos encontrados");
                } catch (Exception e) {
                    log.warn("Error en consulta BD en iteración {}: {}", i + 1, e.getMessage());
                }
                
                // Submétodo 2: Llamada a servicio externo (monitoreado)
                try {
                    String respuestaServicio = self.llamarServicioExternoDesdeSubmetodo();
                    totalLlamadasServicio++;
                    String mensajeServicio = respuestaServicio != null && !respuestaServicio.isEmpty() 
                        ? "Servicio externo respondió: " + respuestaServicio.substring(0, Math.min(50, respuestaServicio.length()))
                        : "Servicio externo respondió";
                    datosProcesados.add("Iteración " + (i + 1) + ": " + mensajeServicio);
                } catch (Exception e) {
                    log.warn("Error en servicio externo en iteración {}: {}", i + 1, e.getMessage());
                    datosProcesados.add("Iteración " + (i + 1) + ": Error en servicio externo - " + e.getMessage());
                }
                
                // Pequeña pausa para simular procesamiento
                try {
                    Thread.sleep(100); // 100ms de delay por iteración
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            
            resultados.put("iteraciones_completadas", iteraciones);
            resultados.put("total_consultas_bd", totalConsultasBD);
            resultados.put("total_llamadas_servicio", totalLlamadasServicio);
            resultados.put("datos_procesados", datosProcesados);
            resultados.put("mensaje", "Procesamiento completo exitoso");
            
            log.info("Procesamiento completo finalizado: {} consultas BD, {} llamadas servicio", 
                    totalConsultasBD, totalLlamadasServicio);
            
        } catch (Exception e) {
            log.error("Error en procesamiento completo: {}", e.getMessage());
            resultados.put("error", e.getMessage());
            throw e; // Re-lanzar para que GlobalExceptionHandler lo capture
        }
        
        return resultados;
    }
    
    /**
     * Submétodo 1: Consulta a BD
     * Monitoreado para ver su tiempo y memoria
     */
    @MonitorPerformance(
        description = "Submétodo: Consulta productos desde BD",
        trackMemory = true,
        trackInternalCalls = false,
        slowThreshold = 200,
        criticalThreshold = 2000,
        memoryThreshold = 5,
        criticalMemoryThreshold = 20
    )
    @Transactional(readOnly = true)
    public List<EjemploServiceEntity> consultarProductosDesdeSubmetodo() {
        log.debug("Consultando productos desde submétodo");
        return ejemploRepository.findAll();
    }
    
    /**
     * Submétodo 2: Llamada a servicio externo
     * Monitoreado para ver su tiempo y memoria
     */
    @MonitorPerformance(
        description = "Submétodo: Llamada a servicio externo",
        trackMemory = true,
        trackInternalCalls = false,
        slowThreshold = 1000,
        criticalThreshold = 5000,
        memoryThreshold = 5,
        criticalMemoryThreshold = 20
    )
    public String llamarServicioExternoDesdeSubmetodo() {
        log.debug("Llamando a servicio externo desde submétodo");
        try {
            // Llamar a servicio externo usando Feign
            return clienteNegocio.obtenerJsonExterno();
        } catch (Exception e) {
            log.warn("Error en llamada a servicio externo: {}", e.getMessage());
            return "Error: " + e.getMessage();
        }
    }
}
