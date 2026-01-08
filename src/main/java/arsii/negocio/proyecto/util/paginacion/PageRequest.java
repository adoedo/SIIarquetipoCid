package arsii.negocio.proyecto.util.paginacion;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.ArrayList;
import java.util.List;

/**
 * DTO genérico para solicitud de paginación y ordenamiento
 * Convierte a Pageable de Spring Data para uso en repositorios
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-15
 */
public class PageRequest {
    
    private int pagina = 0;
    private int tamano = 10;
    private List<SortCriteria> ordenamiento;
    
    public PageRequest() {
        this.ordenamiento = new ArrayList<>();
    }
    
    public PageRequest(int pagina, int tamano) {
        this.pagina = pagina;
        this.tamano = tamano;
        this.ordenamiento = new ArrayList<>();
    }
    
    public PageRequest(int pagina, int tamano, String campo, String direccion) {
        this.pagina = pagina;
        this.tamano = tamano;
        this.ordenamiento = new ArrayList<>();
        if (campo != null && direccion != null) {
            this.ordenamiento.add(new SortCriteria(campo, direccion));
        }
    }
    
    public int getPagina() {
        return pagina;
    }
    
    public void setPagina(int pagina) {
        this.pagina = pagina < 0 ? 0 : pagina;
    }
    
    public int getTamano() {
        return tamano;
    }
    
    public void setTamano(int tamano) {
        this.tamano = tamano <= 0 ? 10 : tamano;
    }
    
    public List<SortCriteria> getOrdenamiento() {
        return ordenamiento;
    }
    
    public void setOrdenamiento(List<SortCriteria> ordenamiento) {
        this.ordenamiento = ordenamiento != null ? ordenamiento : new ArrayList<>();
    }
    
    /**
     * Agrega un criterio de ordenamiento
     * 
     * @param campo Campo por el cual ordenar
     * @param direccion Dirección: "ASC" o "DESC"
     */
    public void addOrdenamiento(String campo, String direccion) {
        if (campo != null && !campo.trim().isEmpty()) {
            this.ordenamiento.add(new SortCriteria(campo, direccion));
        }
    }
    
    /**
     * Convierte este PageRequest a Pageable de Spring Data
     * Útil para usar directamente en repositorios JPA
     * 
     * @return Pageable de Spring Data
     */
    public Pageable toPageable() {
        Sort sort = null;
        
        if (ordenamiento != null && !ordenamiento.isEmpty()) {
            List<Sort.Order> orders = new ArrayList<>();
            for (SortCriteria criteria : ordenamiento) {
                Sort.Direction direction = "DESC".equalsIgnoreCase(criteria.getDireccion()) 
                    ? Sort.Direction.DESC 
                    : Sort.Direction.ASC;
                orders.add(new Sort.Order(direction, criteria.getCampo()));
            }
            sort = Sort.by(orders);
        }
        
        return sort != null 
            ? org.springframework.data.domain.PageRequest.of(pagina, tamano, sort)
            : org.springframework.data.domain.PageRequest.of(pagina, tamano);
    }
    
    /**
     * Calcula el offset (número de registros a saltar)
     * 
     * @return Offset calculado
     */
    public int getOffset() {
        return pagina * tamano;
    }
    
    /**
     * Builder pattern para construcción fluida
     */
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder {
        private int pagina = 0;
        private int tamano = 10;
        private List<SortCriteria> ordenamiento = new ArrayList<>();
        
        public Builder pagina(int pagina) {
            this.pagina = pagina;
            return this;
        }
        
        public Builder tamano(int tamano) {
            this.tamano = tamano;
            return this;
        }
        
        public Builder ordenamiento(String campo, String direccion) {
            this.ordenamiento.add(new SortCriteria(campo, direccion));
            return this;
        }
        
        public Builder ordenamiento(List<SortCriteria> ordenamiento) {
            this.ordenamiento = ordenamiento;
            return this;
        }
        
        public PageRequest build() {
            PageRequest request = new PageRequest();
            request.setPagina(pagina);
            request.setTamano(tamano);
            request.setOrdenamiento(ordenamiento);
            return request;
        }
    }
}

