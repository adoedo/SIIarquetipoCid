package arsii.negocio.proyecto.util.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import arsii.negocio.proyecto.util.entity.Usuario;

/**
 * Repository para pruebas de errores de base de datos
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Repository
public interface ErrorTestRepository extends JpaRepository<Usuario, Long> {
    
    /**
     * Query con tabla inexistente - Genera error ORA-00942 o equivalente
     */
    @Query(value = "SELECT * FROM tabla_que_no_existe", nativeQuery = true)
    void consultarTablaInexistente();
    
    /**
     * Query con columna inexistente - Genera error ORA-00904 o equivalente
     */
    @Query(value = "SELECT id, nombre, columna_que_no_existe FROM usuarios", nativeQuery = true)
    void consultarColumnaInexistente();
    
    /**
     * Query con sintaxis SQL incorrecta - Genera error de sintaxis
     * SELECT FROM sin especificar qué campos (sintaxis inválida)
     */
    @Query(value = "SELECT FROM usuarios WHERE id = 1", nativeQuery = true)
    void consultarConSintaxisIncorrecta();
}

