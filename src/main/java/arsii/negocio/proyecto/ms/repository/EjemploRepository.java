package arsii.negocio.proyecto.ms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import arsii.negocio.proyecto.ms.entity.EjemploServiceEntity;

/**
 * Repository de ejemplo
 * Muestra cómo usar queries complejas con @Query
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@Repository
public interface EjemploRepository extends JpaRepository<EjemploServiceEntity, Long> {

    /**
     * Query compleja: Buscar productos por categoría con precio mayor al promedio de la categoría
     * Ejemplo de query JPQL con subquery y agregación (AVG)
     */
    @Query("SELECT p FROM EjemploServiceEntity p " +
           "WHERE p.categoria = :categoria " +
           "AND p.precio > (SELECT AVG(p2.precio) FROM EjemploServiceEntity p2 WHERE p2.categoria = :categoria) " +
           "AND p.activo = true " +
           "ORDER BY p.precio DESC")
    List<EjemploServiceEntity> findProductosCarosPorCategoria(@Param("categoria") String categoria);
    
    /**
     * Query compleja: Buscar productos con bajo stock (menor al 10% del promedio de stock)
     * Ejemplo de query JPQL con subquery, cálculo y condición
     */
    @Query("SELECT p FROM EjemploServiceEntity p " +
           "WHERE p.stock < (SELECT AVG(p2.stock) * 0.1 FROM EjemploServiceEntity p2) " +
           "AND p.activo = true " +
           "ORDER BY p.stock ASC")
    List<EjemploServiceEntity> findProductosConBajoStock();
}
