package arsii.negocio.proyecto.util.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import arsii.negocio.proyecto.util.entity.Usuario;
import arsii.negocio.proyecto.util.service.UsuarioService;

/**
 * Controller REST para la gestión de Usuarios
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    /**
     * Obtiene todos los usuarios
     * GET /api/usuarios
     * 
     * @return Lista de todos los usuarios
     */
    @GetMapping
    public ResponseEntity<List<Usuario>> getAllUsuarios() {
        List<Usuario> usuarios = usuarioService.findAll();
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Obtiene un usuario por ID
     * GET /api/usuarios/{id}
     * 
     * @param id ID del usuario
     * @return Usuario encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getUsuarioById(@PathVariable Long id) {
        Usuario usuario = usuarioService.findById(id);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Obtiene todos los usuarios activos
     * GET /api/usuarios/activos
     * 
     * @return Lista de usuarios activos
     */
    @GetMapping("/activos")
    public ResponseEntity<List<Usuario>> getUsuariosActivos() {
        List<Usuario> usuarios = usuarioService.findActivos();
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Busca usuarios por nombre (búsqueda parcial)
     * GET /api/usuarios/buscar?nombre=Juan
     * 
     * @param nombre Nombre a buscar
     * @return Lista de usuarios que coinciden
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<Usuario>> buscarPorNombre(@RequestParam String nombre) {
        List<Usuario> usuarios = usuarioService.buscarPorNombre(nombre);
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Busca usuario por email
     * GET /api/usuarios/email/{email}
     * 
     * @param email Email del usuario
     * @return Usuario encontrado
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<Usuario> getUsuarioByEmail(@PathVariable String email) {
        Usuario usuario = usuarioService.buscarPorEmail(email);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

