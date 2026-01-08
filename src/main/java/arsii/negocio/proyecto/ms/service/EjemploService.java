package arsii.negocio.proyecto.ms.service;

import java.util.List;
import java.util.Map;

import arsii.negocio.proyecto.ms.dto.EjemploTo;

/**
 * Interface de servicio de ejemplo
 * Define los métodos disponibles para queries complejas con @Query
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
public interface EjemploService {

    /**
     * Buscar productos con bajo stock (query compleja)
     * Query que busca productos con stock menor al 10% del promedio
     */
    List<EjemploTo> buscarProductosConBajoStock();
    
    /**
     * Buscar productos caros por categoría (query compleja)
     * Query que busca productos con precio mayor al promedio de su categoría
     */
    List<EjemploTo> buscarProductosCarosPorCategoria(String categoria);
    
    /**
     * Procesamiento completo con monitoreo (método padre con submétodos)
     * Ejemplo de método que hace loop, llama a BD y servicio externo
     * 
     * @param iteraciones Número de iteraciones del loop
     * @return Map con resultados del procesamiento
     */
    Map<String, Object> procesamientoCompletoConMonitoreo(int iteraciones);
}
