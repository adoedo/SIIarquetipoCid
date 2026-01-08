package arsii.negocio.proyecto.util.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import arsii.negocio.proyecto.ms.config.FeignConfig;

/**
 * Cliente Feign para pruebas de errores de servicios externos
 * Usa httpbin.org como servicio de prueba público
 * La URL se configura en application.properties
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@FeignClient(
    name = "errorTestClient",
    url = "${error.test.feign.url}",
    configuration = FeignConfig.class
)
public interface ErrorTestFeignClient {
    
    /**
     * Error 1: URL mal puesta - Genera error 404
     * Intenta acceder a un endpoint que no existe
     */
    @GetMapping("/endpoint-que-no-existe-404")
    String errorUrlMalPuesta();
    
    /**
     * Error 2: Timeout - Servicio que tarda mucho en responder
     * httpbin.org/delay/30 tarda 30 segundos, pero configuramos timeout de 2 segundos
     */
    @GetMapping("/delay/30")
    String errorTimeout();
    
    /**
     * Servicio con delay para pruebas de monitoreo
     * httpbin.org/delay/5 tarda 5 segundos
     */
    @GetMapping("/delay/5")
    String delay5();
    
    /**
     * Error 3: Error 500 - Servicio que falla con error interno
     * httpbin.org/status/500 devuelve un error 500
     */
    @GetMapping("/status/500")
    String errorServidor();
}

