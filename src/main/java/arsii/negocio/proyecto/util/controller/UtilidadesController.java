package arsii.negocio.proyecto.util.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import arsii.negocio.proyecto.util.dto.UsuarioDto;
import arsii.negocio.proyecto.util.manejoErrores.respuesta.SimpleResponse;
import arsii.negocio.proyecto.util.paginacion.PageRequest;
import arsii.negocio.proyecto.util.paginacion.PageResponse;
import arsii.negocio.proyecto.util.service.UtilidadesService;

/**
 * Controller para demostrar el uso de utilidades: mapeo, paginación y fechas
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@RestController
@RequestMapping("/api/utilidades")
public class UtilidadesController {
    
    @Autowired
    private UtilidadesService utilidadesService;
    
    /**
     * Buscar usuarios paginados con mapeo y formateo de fechas
     * GET /api/utilidades/usuarios-paginados?pagina=0&tamano=10&campo=nombre&direccion=ASC
     * 
     * @param pagina Número de página (0-indexed)
     * @param tamano Tamaño de la página
     * @param campo Campo para ordenar (opcional)
     * @param direccion Dirección de ordenamiento: ASC o DESC (opcional)
     * @return PageResponse con UsuarioDto paginados
     */
    @GetMapping("/usuarios-paginados")
    public ResponseEntity<SimpleResponse> buscarUsuariosPaginados(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamano,
            @RequestParam(required = false) String campo,
            @RequestParam(required = false) String direccion) {
        
        // Crear PageRequest usando el utilitario de paginación
        PageRequest pageRequest = new PageRequest(pagina, tamano);
        if (campo != null && direccion != null) {
            pageRequest.addOrdenamiento(campo, direccion);
        }
        
        // Buscar usuarios paginados y mapeados
        PageResponse<UsuarioDto> resultado = utilidadesService.buscarUsuariosPaginados(pageRequest);
        
        return ResponseEntity.ok(SimpleResponse.success("Usuarios paginados obtenidos exitosamente", resultado));
    }
}

