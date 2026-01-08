package arsii.negocio.proyecto.util.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO para la entidad Usuario
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDto {
    
    private Long id;
    private String nombre;
    private String email;
    private LocalDate fechaNacimiento;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
    
    // Campos adicionales calculados (para demostrar uso de FechaUtil)
    private String fechaNacimientoFormateada;
    private String edadCalculada;
}

