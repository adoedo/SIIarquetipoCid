package arsii.negocio.proyecto.util.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import arsii.negocio.proyecto.util.dto.UsuarioDto;
import arsii.negocio.proyecto.util.entity.Usuario;
import arsii.negocio.proyecto.util.fechaUtil.FechaUtil;
import arsii.negocio.proyecto.util.mapeoGenerico.GenericMapper;
import arsii.negocio.proyecto.util.paginacion.PageRequest;
import arsii.negocio.proyecto.util.paginacion.PageResponse;
import arsii.negocio.proyecto.util.repository.UsuarioRepository;

/**
 * Servicio para demostrar el uso de utilidades: mapeo, paginación y fechas
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Service
@Transactional
public class UtilidadesService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    /**
     * Busca usuarios paginados y los mapea a DTO con fechas formateadas
     * 
     * @param pageRequest Parámetros de paginación
     * @return PageResponse con UsuarioDto paginados
     */
    public PageResponse<UsuarioDto> buscarUsuariosPaginados(PageRequest pageRequest) {
        // 1. Buscar usuarios paginados usando Spring Data JPA
        Page<Usuario> usuariosPage = usuarioRepository.findAll(pageRequest.toPageable());
        
        // 2. Mapear entidades a DTOs usando GenericMapper
        List<UsuarioDto> usuariosDto = usuariosPage.getContent().stream()
            .map(usuario -> {
                // Mapear entidad a DTO usando GenericMapper
                UsuarioDto dto = GenericMapper.map(usuario, UsuarioDto.class);
                
                // 3. Usar FechaUtil para formatear y calcular fechas
                if (dto.getFechaNacimiento() != null) {
                    // Formatear fecha de nacimiento usando FechaUtil
                    dto.setFechaNacimientoFormateada(
                        FechaUtil.format(dto.getFechaNacimiento(), "dd/MM/yyyy")
                    );
                    
                    // Calcular edad (años entre fecha de nacimiento y hoy)
                    long añosEntre = java.time.temporal.ChronoUnit.YEARS.between(
                        dto.getFechaNacimiento(), 
                        LocalDate.now()
                    );
                    dto.setEdadCalculada(añosEntre + " años");
                }
                
                // Formatear fecha de creación si existe
                if (dto.getFechaCreacion() != null) {
                    // Podríamos agregar un campo para fecha de creación formateada si lo necesitáramos
                }
                
                return dto;
            })
            .collect(Collectors.toList());
        
        // 4. Crear PageResponse usando el utilitario de paginación
        return new PageResponse<>(
            usuariosDto,
            pageRequest.getPagina(),
            pageRequest.getTamano(),
            usuariosPage.getTotalElements()
        );
    }
}

