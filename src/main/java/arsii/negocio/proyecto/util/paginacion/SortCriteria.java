package arsii.negocio.proyecto.util.paginacion;

/**
 * Criterio de ordenamiento para paginación
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-15
 */
public class SortCriteria {
    
    private String campo;
    private String direccion; // "ASC" o "DESC"
    
    public SortCriteria() {
    }
    
    public SortCriteria(String campo, String direccion) {
        this.campo = campo;
        this.direccion = direccion != null ? direccion.toUpperCase() : "ASC";
    }
    
    public String getCampo() {
        return campo;
    }
    
    public void setCampo(String campo) {
        this.campo = campo;
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public void setDireccion(String direccion) {
        this.direccion = direccion != null ? direccion.toUpperCase() : "ASC";
    }
    
    /**
     * Verifica si el ordenamiento es descendente
     * 
     * @return true si es DESC, false si es ASC
     */
    public boolean isDescendente() {
        return "DESC".equalsIgnoreCase(direccion);
    }
}

