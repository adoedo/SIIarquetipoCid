package arsii.negocio.proyecto.util.manejoErrores.identificadores;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Component;

/**
 * Generador de códigos de error únicos
 * Formato: ERR-YYYYMMDD-XXX (ejemplo: ERR-20250830-001)
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Component
public class ErrorCodeGenerator {
    
    private static final AtomicLong counter = new AtomicLong(1);
    
    /**
     * Genera un código de error único con timestamp
     * @return Código en formato ERR-YYYYMMDD-XXX
     */
    public String generateErrorCode() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        long sequence = counter.getAndIncrement();
        return String.format("ERR-%s-%03d", timestamp, sequence);
    }
}

