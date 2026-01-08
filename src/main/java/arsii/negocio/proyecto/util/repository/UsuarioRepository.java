package arsii.negocio.proyecto.util.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import arsii.negocio.proyecto.util.entity.Usuario;

/**
 * Repository para la entidad Usuario
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    /**
     * Busca usuarios por email
     */
    Usuario findByEmail(String email);
    
    /**
     * Busca usuarios activos
     */
    List<Usuario> findByActivoTrue();
    
    /**
     * Busca usuarios inactivos
     */
    List<Usuario> findByActivoFalse();
    
    /**
     * Busca usuarios por nombre (búsqueda parcial, case insensitive)
     */
    List<Usuario> findByNombreContainingIgnoreCase(String nombre);
}

