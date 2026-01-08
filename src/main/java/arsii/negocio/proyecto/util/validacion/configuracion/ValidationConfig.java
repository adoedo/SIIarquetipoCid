package arsii.negocio.proyecto.util.validacion.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import jakarta.validation.Validation;
import jakarta.validation.Validator;

/**
 * Configuración para Bean Validation (Jakarta Validation)
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Configuration
public class ValidationConfig {
    @Bean
    public Validator validator() {
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            return factory.getValidator();
        }
    }
}

