package arsii.negocio.proyecto.ms.cliente;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import arsii.negocio.proyecto.ms.config.FeignConfig;

/**
 * Cliente Feign de ejemplo para llamadas a servicios externos
 * Muestra cómo crear un Feign Client para consumir APIs REST externas
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@FeignClient(
    name = "clienteNegocio",
    url = "${servicio.externo.url:https://httpbin.org}", // URL configurable, por defecto httpbin.org
    configuration = FeignConfig.class
)
public interface ClienteNegocio {
    
    /**
     * Ejemplo de GET a servicio externo
     * Obtiene información de un endpoint externo
     */
    @GetMapping("/get1")
    String obtenerInformacionExterna();
    
    /**
     * Ejemplo de GET con parámetro en la URL
     */
    @GetMapping("/json")
    String obtenerJsonExterno();
    
    /**
     * Ejemplo de GET con path variable
     */
    @GetMapping("/delay/{segundos}")
    String obtenerConDelay(@PathVariable("segundos") Integer segundos);
}
