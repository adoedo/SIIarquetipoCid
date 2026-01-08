package arsii.negocio.proyecto.util.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import arsii.negocio.proyecto.util.client.ErrorTestFeignClient;
import arsii.negocio.proyecto.util.entity.Usuario;
import arsii.negocio.proyecto.util.manejoErrores.respuesta.SimpleResponse;
import arsii.negocio.proyecto.util.monitoreo.anotacion.MonitorPerformance;
import arsii.negocio.proyecto.util.monitoreo.aspecto.PerformanceAspect;
import arsii.negocio.proyecto.util.monitoreo.dto.MethodExecutionInfo;
import arsii.negocio.proyecto.util.repository.UsuarioRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Servicio para pruebas de monitoreo de performance y memoria
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Service
@Transactional
public class MonitoreoService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private ErrorTestFeignClient errorTestFeignClient;
    
    @Autowired
    private PerformanceAspect performanceAspect;
    
    // Auto-inyección para permitir que Spring AOP intercepte llamadas a métodos internos
    @Autowired
    @org.springframework.context.annotation.Lazy
    private MonitoreoService self;
    
    /**
     * Servicio 1: Consulta simple a BD
     * Monitorea tiempo y memoria de una consulta simple a la base de datos
     */
    @MonitorPerformance(
        description = "Consulta simple a base de datos - Listar usuarios",
        trackMemory = true,
        trackInternalCalls = false,
        slowThreshold = 100,
        criticalThreshold = 1000,
        memoryThreshold = 10,
        criticalMemoryThreshold = 50
    )
    public SimpleResponse consultarUsuariosSimple() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        
        Map<String, Object> datos = new HashMap<>();
        datos.put("total_usuarios", usuarios.size());
        datos.put("mensaje", "Consulta simple a BD completada");
        
        return SimpleResponse.success("Consulta exitosa", datos);
    }
    
    /**
     * Servicio 2: Consulta a BD + Llamada a servicio externo con demora
     * Para aumentar el tiempo de ejecución del servicio principal
     */
    @MonitorPerformance(
        description = "Consulta BD + Servicio externo con demora",
        trackMemory = true,
        trackInternalCalls = true,
        slowThreshold = 500,
        criticalThreshold = 5000,
        memoryThreshold = 10,
        criticalMemoryThreshold = 50
    )
    public SimpleResponse consultarBdYServicioExterno() {
        // Paso 1: Consulta a BD
        List<Usuario> usuarios = usuarioRepository.findAll();
        
        // Paso 2: Llamada a servicio externo con demora (delay de 5 segundos)
        // Esto aumentará el tiempo total de ejecución
        try {
            // Llamar a un endpoint que tiene delay
            // El resultado no se usa, solo para demostrar la llamada y medir tiempo
            self.llamarServicioConDelay();
        } catch (Exception e) {
            // Si falla, continuamos igual (timeout esperado)
        }
        
        Map<String, Object> datos = new HashMap<>();
        datos.put("total_usuarios", usuarios.size());
        datos.put("servicio_externo_llamado", true);
        datos.put("mensaje", "Consulta BD + servicio externo completada");
        
        return SimpleResponse.success("Proceso completado", datos);
    }
    
    /**
     * Submétodo: Llamada a servicio externo con delay
     * Se monitorea por separado si trackInternalCalls = true
     */
    @MonitorPerformance(
        description = "Llamada a servicio externo con delay",
        trackMemory = true,
        trackInternalCalls = false,
        slowThreshold = 3000,
        criticalThreshold = 10000,
        memoryThreshold = 5,
        criticalMemoryThreshold = 20
    )
    public String llamarServicioConDelay() {
        try {
            // Llamar a un endpoint con delay de 5 segundos
            // Como el timeout está en 2 segundos, fallará por timeout
            // pero el tiempo de ejecución hasta el timeout será medido
            return errorTestFeignClient.delay5();
        } catch (Exception e) {
            // Si falla por timeout, retornamos un mensaje
            // El tiempo de ejecución hasta el timeout será medido
            return "Timeout esperado después de ~2 segundos";
        }
    }
    
    /**
     * Servicio 3: Lógica pesada que consume ~50MB de memoria
     * Procesa grandes cantidades de datos en memoria
     */
    @MonitorPerformance(
        description = "Procesamiento pesado - Alto consumo de memoria (~50MB)",
        trackMemory = true,
        trackInternalCalls = false,
        slowThreshold = 500,
        criticalThreshold = 5000,
        memoryThreshold = 30,
        criticalMemoryThreshold = 100
    )
    public SimpleResponse procesarDatosPesados() {
        // Crear una lista grande de objetos en memoria (~50MB)
        List<Map<String, Object>> datosPesados = new ArrayList<>();
        
        // Crear aproximadamente 50MB de datos
        // Cada objeto ocupa ~1KB, necesitamos ~50,000 objetos
        for (int i = 0; i < 50000; i++) {
            Map<String, Object> objeto = new HashMap<>();
            objeto.put("id", i);
            objeto.put("nombre", "Objeto " + i);
            objeto.put("descripcion", "Descripción detallada del objeto número " + i + " con información adicional para ocupar más espacio en memoria");
            objeto.put("datos", new byte[1024]); // 1KB de datos binarios
            objeto.put("fecha", LocalDateTime.now());
            objeto.put("activo", true);
            objeto.put("valor", Math.random() * 1000);
            objeto.put("lista_interna", generarListaInterna());
            datosPesados.add(objeto);
        }
        
        // Procesar los datos (simular procesamiento)
        int totalProcesados = 0;
        for (Map<String, Object> dato : datosPesados) {
            // Simular procesamiento
            dato.get("nombre"); // Leer datos para simular procesamiento
            totalProcesados++;
        }
        
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("total_objetos_procesados", totalProcesados);
        resultado.put("tamano_aproximado_mb", 50);
        resultado.put("mensaje", "Procesamiento pesado completado");
        
        return SimpleResponse.success("Procesamiento completado", resultado);
    }
    
    /**
     * Método auxiliar para generar lista interna (aumenta consumo de memoria)
     */
    private List<String> generarListaInterna() {
        List<String> lista = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            lista.add("Elemento " + i + " con información adicional para ocupar más memoria");
        }
        return lista;
    }
    
    /**
     * Servicio 4: Servicio padre con múltiples submétodos monitoreados
     * Ejecuta 3 operaciones diferentes:
     * 1. Consulta a BD
     * 2. Llamada a servicio externo
     * 3. Procesamiento complejo
     */
    @MonitorPerformance(
        description = "Servicio padre con múltiples submétodos monitoreados",
        trackMemory = true,
        trackInternalCalls = true,
        slowThreshold = 1000,
        criticalThreshold = 10000,
        memoryThreshold = 20,
        criticalMemoryThreshold = 100
    )
    public SimpleResponse servicioPadreConSubmetodos() {
        Map<String, Object> datos = new HashMap<>();
        datos.put("mensaje", "Servicio padre ejecutando múltiples operaciones monitoreadas");
        
        // Submétodo 1: Consulta a BD
        try {
            List<Usuario> usuarios = self.consultarUsuariosDesdeSubmetodo();
            datos.put("total_usuarios_encontrados", usuarios != null ? usuarios.size() : 0);
            datos.put("consulta_bd_exitosa", true);
        } catch (Exception e) {
            datos.put("consulta_bd_exitosa", false);
            datos.put("error_bd", e.getMessage());
        }
        
        // Submétodo 2: Llamada a servicio externo
        try {
            String resultadoServicio = self.llamarServicioExternoDesdeSubmetodo();
            datos.put("servicio_externo_llamado", true);
            datos.put("resultado_servicio", resultadoServicio != null ? "OK" : "Sin resultado");
        } catch (Exception e) {
            datos.put("servicio_externo_llamado", false);
            datos.put("error_servicio_externo", e.getMessage());
        }
        
        // Submétodo 3: Procesamiento complejo
        try {
            Map<String, Object> resultadoProcesamiento = self.procesamientoComplejoDesdeSubmetodo();
            datos.put("procesamiento_completo", true);
            datos.put("elementos_procesados", resultadoProcesamiento.get("total"));
            datos.put("tiempo_procesamiento_ms", resultadoProcesamiento.get("tiempo_procesamiento_ms"));
        } catch (Exception e) {
            datos.put("procesamiento_completo", false);
            datos.put("error_procesamiento", e.getMessage());
        }
        
        datos.put("operaciones_completadas", 3);
        datos.put("timestamp", System.currentTimeMillis());
        
        return SimpleResponse.success("Servicio padre completado con todos los submétodos", datos);
    }
    
    /**
     * Submétodo 1: Consulta a BD
     * Monitoreado para ver su tiempo y memoria
     */
    @MonitorPerformance(
        description = "Submétodo: Consulta a base de datos",
        trackMemory = true,
        trackInternalCalls = false,
        slowThreshold = 200,
        criticalThreshold = 2000,
        memoryThreshold = 5,
        criticalMemoryThreshold = 20
    )
    public List<Usuario> consultarUsuariosDesdeSubmetodo() {
        return usuarioRepository.findAll();
    }
    
    /**
     * Submétodo 2: Llamada a servicio externo
     * Monitoreado para ver su tiempo y memoria
     */
    @MonitorPerformance(
        description = "Submétodo: Llamada a servicio externo",
        trackMemory = true,
        trackInternalCalls = false,
        slowThreshold = 3000,
        criticalThreshold = 10000,
        memoryThreshold = 5,
        criticalMemoryThreshold = 20
    )
    public String llamarServicioExternoDesdeSubmetodo() {
        try {
            // Llamar a un servicio que responde rápido (sin delay)
            // Usaremos un endpoint que responde normalmente
            return errorTestFeignClient.errorServidor(); // Este puede fallar, pero mediremos el tiempo
        } catch (Exception e) {
            // Si falla, retornamos un mensaje
            // El tiempo de ejecución hasta el error será medido
            return "Error en servicio externo: " + e.getMessage();
        }
    }
    
    /**
     * Submétodo 3: Procesamiento complejo
     * Monitoreado para ver su tiempo y memoria
     */
    @MonitorPerformance(
        description = "Submétodo: Procesamiento complejo con lógica pesada",
        trackMemory = true,
        trackInternalCalls = false,
        slowThreshold = 500,
        criticalThreshold = 5000,
        memoryThreshold = 20,
        criticalMemoryThreshold = 80
    )
    public Map<String, Object> procesamientoComplejoDesdeSubmetodo() {
        // Simular procesamiento complejo: ordenamiento, transformaciones, cálculos
        List<Map<String, Object>> listaCompleja = new ArrayList<>();
        
        // Crear una lista con datos complejos
        for (int i = 0; i < 10000; i++) {
            Map<String, Object> elemento = new HashMap<>();
            elemento.put("id", i);
            elemento.put("nombre", "Elemento " + i);
            elemento.put("valor", Math.random() * 1000);
            elemento.put("fecha", LocalDateTime.now());
            elemento.put("activo", i % 2 == 0);
            listaCompleja.add(elemento);
        }
        
        // Procesamiento 1: Ordenar por valor
        listaCompleja.sort((a, b) -> {
            Double valorA = (Double) a.get("valor");
            Double valorB = (Double) b.get("valor");
            return valorB.compareTo(valorA); // Orden descendente
        });
        
        // Procesamiento 2: Filtrar solo activos
        List<Map<String, Object>> activos = new ArrayList<>();
        for (Map<String, Object> elemento : listaCompleja) {
            if ((Boolean) elemento.get("activo")) {
                activos.add(elemento);
            }
        }
        
        // Procesamiento 3: Calcular estadísticas
        double suma = 0;
        for (Map<String, Object> elemento : activos) {
            suma += (Double) elemento.get("valor");
        }
        double promedio = activos.isEmpty() ? 0 : suma / activos.size();
        
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("total", listaCompleja.size());
        resultado.put("activos", activos.size());
        resultado.put("promedio_valores", Math.round(promedio * 100.0) / 100.0);
        resultado.put("tiempo_procesamiento_ms", System.currentTimeMillis());
        
        return resultado;
    }
    
    /**
     * Servicio 5: Ver estadísticas de performance de todos los servicios monitoreados
     * Devuelve información completa de todos los métodos monitoreados
     */
    public SimpleResponse verEstadisticasPerformance() {
        Map<String, Object> response = new HashMap<>();
        ConcurrentHashMap<String, MethodExecutionInfo> executions = performanceAspect.getAllExecutions();
        
        // Obtener información de memoria de métricas
        double espacioOcupadoMemoriaMetricas = performanceAspect.getMetricsMemoryUsageMB();
        double limiteMemoriaMetricas = performanceAspect.getMemoryLimitMB();
        
        // Agregar información de memoria
        response.put("espacio_ocupado_memoria_metricas_mb", Math.round(espacioOcupadoMemoriaMetricas * 100.0) / 100.0);
        response.put("limite_memoria_metricas_mb", limiteMemoriaMetricas);
        response.put("porcentaje_uso_memoria", Math.round((espacioOcupadoMemoriaMetricas / limiteMemoriaMetricas) * 100.0) / 100.0);
        
        if (executions.isEmpty()) {
            response.put("mensaje", "No hay métricas disponibles. Ejecuta métodos marcados con @MonitorPerformance primero.");
            return SimpleResponse.success("Sin métricas disponibles", response);
        }
        
        // Separar métodos PADRE de SUBMETODOS
        List<Map<String, Object>> metodosPadres = new ArrayList<>();
        Map<String, List<Map<String, Object>>> submetodosPorPadre = new HashMap<>();
        
        // Primera pasada: identificar padres y submétodos
        for (Map.Entry<String, MethodExecutionInfo> entry : executions.entrySet()) {
            MethodExecutionInfo metodoInfo = entry.getValue();
            String metodoPadreNombre = buscarMetodoPadre(metodoInfo, executions);
            
            if (metodoPadreNombre == null) {
                // Es un método PADRE
                Map<String, Object> metodoData = construirDatosMetodo(metodoInfo, executions);
                metodosPadres.add(metodoData);
                // Inicializar lista de submétodos para este padre
                submetodosPorPadre.put(metodoInfo.getMethodName(), new ArrayList<>());
            } else {
                // Es un SUBMETODO - guardar para agregarlo a su padre después
                Map<String, Object> submetodoData = construirDatosMetodo(metodoInfo, executions);
                submetodosPorPadre.computeIfAbsent(metodoPadreNombre, k -> new ArrayList<>()).add(submetodoData);
            }
        }
        
        // Segunda pasada: agregar submétodos a sus padres correspondientes
        for (Map<String, Object> metodoPadre : metodosPadres) {
            String nombreMetodoPadre = (String) metodoPadre.get("nombre_metodo");
            List<Map<String, Object>> submetodos = submetodosPorPadre.get(nombreMetodoPadre);
            
            if (submetodos != null && !submetodos.isEmpty()) {
                // Ordenar submétodos por tiempo de inicio
                submetodos.sort((a, b) -> {
                    String inicioA = (String) a.get("inicio");
                    String inicioB = (String) b.get("inicio");
                    return inicioA.compareTo(inicioB); // Orden cronológico
                });
                metodoPadre.put("submetodos", submetodos);
                metodoPadre.put("total_submetodos", submetodos.size());
            } else {
                metodoPadre.put("total_submetodos", 0);
            }
        }
        
        // Ordenar métodos padres por tiempo de inicio (más reciente primero)
        metodosPadres.sort((a, b) -> {
            String inicioA = (String) a.get("inicio");
            String inicioB = (String) b.get("inicio");
            return inicioB.compareTo(inicioA);
        });
        
        List<Map<String, Object>> metodosMonitoreados = metodosPadres;
        
        response.put("metodos_monitoreados", metodosMonitoreados);
        response.put("total_metodos", metodosMonitoreados.size());
        response.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        return SimpleResponse.success("Estadísticas de performance", response);
    }
    
    /**
     * Construye los datos de un método (padre o submétodo)
     * 
     * @param metodoInfo Información del método
     * @param executions Todas las ejecuciones disponibles
     * @return Map con los datos del método
     */
    private Map<String, Object> construirDatosMetodo(
            MethodExecutionInfo metodoInfo,
            ConcurrentHashMap<String, MethodExecutionInfo> executions) {
        
        Map<String, Object> metodoData = new HashMap<>();
        metodoData.put("nombre_metodo", metodoInfo.getMethodName());
        
        // Descripción: si no existe o está vacía, poner null
        String descripcion = metodoInfo.getDescription();
        metodoData.put("descripcion", (descripcion == null || descripcion.trim().isEmpty()) ? null : descripcion);
        
        metodoData.put("estado", metodoInfo.getStatus());
        
        // Tiempo
        long tiempoMs = metodoInfo.getExecutionTime();
        metodoData.put("tiempo_ms", tiempoMs);
        metodoData.put("tiempo_formato", formatTiempoLegible(tiempoMs));
        metodoData.put("inicio", metodoInfo.getStartTime().format(DateTimeFormatter.ofPattern("HH:mm:ss.SSS")));
        metodoData.put("fin", metodoInfo.getEndTime().format(DateTimeFormatter.ofPattern("HH:mm:ss.SSS")));
        
        // Métricas de memoria (si están habilitadas)
        // Los umbrales se usan internamente para calcular estado_memoria pero NO se exponen
        if (metodoInfo.isTrackMemory()) {
            double memoryBeforeMB = metodoInfo.getMemoryBefore() / (1024.0 * 1024.0);
            double memoryAfterMB = metodoInfo.getMemoryAfter() / (1024.0 * 1024.0);
            double memoryPeakMB = metodoInfo.getMemoryPeak() / (1024.0 * 1024.0);
            double memoryUsedMB = memoryAfterMB - memoryBeforeMB;
            
            metodoData.put("memoria_antes_mb", Math.round(memoryBeforeMB * 100.0) / 100.0);
            metodoData.put("memoria_despues_mb", Math.round(memoryAfterMB * 100.0) / 100.0);
            metodoData.put("memoria_usada_mb", Math.round(memoryUsedMB * 100.0) / 100.0);
            metodoData.put("memoria_pico_mb", Math.round(memoryPeakMB * 100.0) / 100.0);
            
            // Buscar qué método causó el pico de memoria
            // Buscamos entre los submétodos (métodos ejecutados dentro del rango de tiempo del método padre)
            String metodoPicoMemoria = buscarMetodoPicoMemoria(metodoInfo, executions);
            metodoData.put("metodo_pico_memoria", metodoPicoMemoria);
            
            // Determinar estado de memoria (usa umbrales internamente pero no los expone)
            String estadoMemoria;
            if (memoryUsedMB >= metodoInfo.getCriticalMemoryThreshold()) {
                estadoMemoria = "CRITICO";
            } else if (memoryUsedMB >= metodoInfo.getMemoryThreshold()) {
                estadoMemoria = "ALTO";
            } else {
                estadoMemoria = "NORMAL";
            }
            metodoData.put("estado_memoria", estadoMemoria);
        }
        
        if ("ERROR".equals(metodoInfo.getStatus())) {
            metodoData.put("error", metodoInfo.getErrorMessage());
        }
        
        return metodoData;
    }
    
    /**
     * Limpiar métricas de performance
     * Limpia todas las métricas almacenadas
     * 
     * @return SimpleResponse con resultado de limpieza
     */
    public SimpleResponse limpiarMetricas() {
        performanceAspect.clearAllMetrics();
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Métricas limpiadas exitosamente");
        response.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        response.put("tipo_limpieza", "métricas_performance");
        
        return SimpleResponse.success("Métricas limpiadas", response);
    }
    
    /**
     * Busca el método padre de un método dado
     * Un método padre es aquel que contiene a este método dentro de su rango de tiempo de ejecución
     * 
     * @param metodoHijo El método del cual buscar el padre
     * @param allExecutions Todas las ejecuciones disponibles
     * @return Nombre del método padre, o null si no tiene padre (es un método raíz)
     */
    private String buscarMetodoPadre(
            MethodExecutionInfo metodoHijo, 
            ConcurrentHashMap<String, MethodExecutionInfo> allExecutions) {
        
        // Extraer clase del método hijo
        String metodoHijoNombre = metodoHijo.getMethodName();
        String[] partesHijo = metodoHijoNombre.split("\\.");
        if (partesHijo.length < 2) {
            return null;
        }
        String claseHijo = partesHijo[0];
        String nombreMetodoHijo = partesHijo[1];
        
        // Tiempo de inicio y fin del método hijo
        LocalDateTime inicioHijo = metodoHijo.getStartTime();
        LocalDateTime finHijo = metodoHijo.getEndTime();
        
        // Buscar un método padre que:
        // 1. Sea de la misma clase
        // 2. Sea diferente al método hijo
        // 3. Su tiempo de ejecución contenga completamente al método hijo
        for (Map.Entry<String, MethodExecutionInfo> entry : allExecutions.entrySet()) {
            MethodExecutionInfo posiblePadre = entry.getValue();
            
            String posiblePadreNombre = posiblePadre.getMethodName();
            String[] partesPadre = posiblePadreNombre.split("\\.");
            if (partesPadre.length < 2) {
                continue;
            }
            String clasePadre = partesPadre[0];
            String nombreMetodoPadre = partesPadre[1];
            
            // Condiciones para ser un método padre:
            // 1. Misma clase
            // 2. Diferente método
            // 3. El hijo se ejecutó dentro del rango de tiempo del padre (con margen de tolerancia)
            if (claseHijo.equals(clasePadre) 
                    && !nombreMetodoHijo.equals(nombreMetodoPadre)) {
                
                LocalDateTime inicioPadre = posiblePadre.getStartTime();
                LocalDateTime finPadre = posiblePadre.getEndTime();
                
                // Verificar que el hijo se ejecutó dentro del rango del padre
                // Permitimos un margen de tolerancia de 100ms antes del inicio del padre
                // y 100ms después del fin del padre para manejar pequeñas discrepancias de timing
                long diffInicio = java.time.Duration.between(inicioPadre, inicioHijo).toMillis();
                long diffFin = java.time.Duration.between(finHijo, finPadre).toMillis();
                
                // El hijo debe iniciar después o al mismo tiempo que el padre (con margen)
                // y terminar antes o al mismo tiempo que el padre (con margen)
                if (diffInicio >= -100 && diffFin >= -100) {
                    return posiblePadre.getMethodName();
                }
            }
        }
        
        return null; // No tiene padre, es un método raíz
    }
    
    /**
     * Busca qué método causó el pico de memoria
     * Busca entre los submétodos ejecutados dentro del rango de tiempo del método padre
     * 
     * @param metodoPadre El método padre
     * @param allExecutions Todas las ejecuciones disponibles
     * @return Nombre del método que causó el pico, o null si no se encontró o es el mismo método padre
     */
    private String buscarMetodoPicoMemoria(
            MethodExecutionInfo metodoPadre, 
            ConcurrentHashMap<String, MethodExecutionInfo> allExecutions) {
        
        if (!metodoPadre.isTrackMemory()) {
            return null;
        }
        
        // Extraer clase del método padre
        String metodoPadreNombre = metodoPadre.getMethodName();
        String[] partesPadre = metodoPadreNombre.split("\\.");
        if (partesPadre.length < 2) {
            return null;
        }
        String clasePadre = partesPadre[0];
        String nombreMetodoPadre = partesPadre[1];
        
        // Tiempo de inicio y fin del método padre
        LocalDateTime inicioPadre = metodoPadre.getStartTime();
        LocalDateTime finPadre = metodoPadre.getEndTime();
        
        // Buscar el submétodo con mayor consumo de memoria
        MethodExecutionInfo metodoConMayorMemoria = null;
        double mayorMemoriaUsadaMB = 0;
        
        for (Map.Entry<String, MethodExecutionInfo> entry : allExecutions.entrySet()) {
            MethodExecutionInfo posibleSubMetodo = entry.getValue();
            
            // Verificar si es un submétodo válido
            String posibleSubMetodoNombre = posibleSubMetodo.getMethodName();
            String[] partesSub = posibleSubMetodoNombre.split("\\.");
            if (partesSub.length < 2) {
                continue;
            }
            String claseSub = partesSub[0];
            String nombreMetodoSub = partesSub[1];
            
            // Condiciones para ser un submétodo:
            // 1. Misma clase
            // 2. Diferente método (no es el mismo método padre)
            // 3. Se ejecutó dentro del rango de tiempo del padre
            if (clasePadre.equals(claseSub) 
                    && !nombreMetodoPadre.equals(nombreMetodoSub)
                    && posibleSubMetodo.getStartTime().compareTo(inicioPadre) >= 0
                    && posibleSubMetodo.getEndTime().compareTo(finPadre) <= 0
                    && posibleSubMetodo.isTrackMemory()) {
                
                // Calcular memoria usada por este submétodo
                double memoryBeforeMB = posibleSubMetodo.getMemoryBefore() / (1024.0 * 1024.0);
                double memoryAfterMB = posibleSubMetodo.getMemoryAfter() / (1024.0 * 1024.0);
                double memoryUsedMB = memoryAfterMB - memoryBeforeMB;
                
                // Si este submétodo usó más memoria, actualizar
                if (memoryUsedMB > mayorMemoriaUsadaMB) {
                    mayorMemoriaUsadaMB = memoryUsedMB;
                    metodoConMayorMemoria = posibleSubMetodo;
                }
            }
        }
        
        // Si encontramos un submétodo con mayor consumo, retornar su nombre
        if (metodoConMayorMemoria != null) {
            return metodoConMayorMemoria.getMethodName();
        }
        
        // Si no se encontró ningún submétodo, el pico fue causado por el método padre mismo
        return metodoPadre.getMethodName();
    }
    
    /**
     * Formatea el tiempo en un formato legible
     */
    private String formatTiempoLegible(long tiempoMs) {
        if (tiempoMs < 1000) {
            return tiempoMs + "ms";
        } else if (tiempoMs < 60000) {
            double segundos = tiempoMs / 1000.0;
            return Math.round(segundos * 100.0) / 100.0 + "s";
        } else {
            long minutos = tiempoMs / 60000;
            long segundos = (tiempoMs % 60000) / 1000;
            return minutos + "m " + segundos + "s";
        }
    }
}

