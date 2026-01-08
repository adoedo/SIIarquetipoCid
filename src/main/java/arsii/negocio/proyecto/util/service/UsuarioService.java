package arsii.negocio.proyecto.util.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import arsii.negocio.proyecto.util.entity.Usuario;
import arsii.negocio.proyecto.util.repository.UsuarioRepository;

/**
 * Servicio para la gestión de Usuarios
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Service
@Transactional
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    /**
     * Obtiene todos los usuarios
     * @return Lista de todos los usuarios
     */
    @Transactional(readOnly = true)
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }
    
    /**
     * Obtiene un usuario por ID
     * @param id ID del usuario
     * @return Usuario encontrado o null
     */
    @Transactional(readOnly = true)
    public Usuario findById(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }
    
    /**
     * Obtiene todos los usuarios activos
     * @return Lista de usuarios activos
     */
    @Transactional(readOnly = true)
    public List<Usuario> findActivos() {
        return usuarioRepository.findByActivoTrue();
    }
    
    /**
     * Busca usuarios por nombre (búsqueda parcial)
     * @param nombre Nombre a buscar
     * @return Lista de usuarios que coinciden
     */
    @Transactional(readOnly = true)
    public List<Usuario> buscarPorNombre(String nombre) {
        return usuarioRepository.findByNombreContainingIgnoreCase(nombre);
    }
    
    /**
     * Busca usuario por email
     * @param email Email del usuario
     * @return Usuario encontrado o null
     */
    @Transactional(readOnly = true)
    public Usuario buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }
    
    /**
     * Guarda un usuario (crea o actualiza)
     * @param usuario Usuario a guardar
     * @return Usuario guardado
     */
    public Usuario save(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
    
    /**
     * Elimina un usuario por ID
     * @param id ID del usuario a eliminar
     */
    public void deleteById(Long id) {
        usuarioRepository.deleteById(id);
    }
}

