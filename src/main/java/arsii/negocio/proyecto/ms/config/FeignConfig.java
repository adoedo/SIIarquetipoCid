package arsii.negocio.proyecto.ms.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import feign.Logger;
import feign.Retryer;

/**
 * Configuración para Feign Client
 * Incluye logger personalizado, retryer y nivel de logging
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Configuration
public class FeignConfig {
	
    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }

    @Bean
    public Retryer retryer() {
        return new CustomRetryer(); // Usar el retryer personalizado
    }

    @Bean
    public Logger feignLogger() {
        return new CustomFeignLogger();
    }
}
