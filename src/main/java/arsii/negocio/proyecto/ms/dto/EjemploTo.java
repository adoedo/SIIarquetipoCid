package arsii.negocio.proyecto.ms.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO de ejemplo para transferencia de datos
 * Ejemplo de cómo crear DTOs para la capa de presentación
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EjemploTo {

    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;
    private String categoria;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
    
    // Campo adicional para demostrar llamada a servicio externo
    private String informacionExterna;
}
