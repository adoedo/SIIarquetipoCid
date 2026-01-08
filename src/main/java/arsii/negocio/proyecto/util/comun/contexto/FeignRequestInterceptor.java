package arsii.negocio.proyecto.util.comun.contexto;

import org.springframework.stereotype.Component;

import feign.RequestInterceptor;
import feign.RequestTemplate;

/**
 * Interceptor de Feign para capturar información de requests
 * Guarda URL y datos enviados en el contexto
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-05
 */
@Component
public class FeignRequestInterceptor implements RequestInterceptor {
    
    @Override
    public void apply(RequestTemplate template) {
        try {
            // Capturar la URL completa
            String baseUrl = template.feignTarget().url();
            String path = template.url();
            String fullUrl = baseUrl + path;
            
            // Capturar los datos enviados (si hay body)
            String data = "";
            if (template.body() != null && template.body().length > 0) {
                data = new String(template.body());
            }
            
            // Guardar en el contexto
            FeignRequestContext.setCurrentUrl(fullUrl);
            FeignRequestContext.setCurrentData(data);
            FeignRequestContext.setCurrentMethod(template.method());
            
        } catch (Exception e) {
            System.err.println("❌ Error en FeignRequestInterceptor: " + e.getMessage());
        }
    }
}

