package arsii.negocio.proyecto.util.paginacion;

import java.util.List;

/**
 * DTO genérico para respuesta paginada
 * Compatible con cualquier tipo de datos
 * 
 * @param <T> Tipo de los elementos de la lista
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-15
 */
public class PageResponse<T> {
    
    private List<T> contenido;
    private int paginaActual;
    private int tamano;
    private long totalElementos;
    private int totalPaginas;
    private boolean primera;
    private boolean ultima;
    
    public PageResponse() {
    }
    
    /**
     * Constructor completo
     * 
     * @param contenido Lista de elementos
     * @param paginaActual Página actual (0-indexed)
     * @param tamano Tamaño de la página
     * @param totalElementos Total de elementos sin paginar
     */
    public PageResponse(List<T> contenido, int paginaActual, int tamano, long totalElementos) {
        this.contenido = contenido;
        this.paginaActual = paginaActual;
        this.tamano = tamano;
        this.totalElementos = totalElementos;
        this.totalPaginas = tamano > 0 ? (int) Math.ceil((double) totalElementos / tamano) : 0;
        this.primera = paginaActual == 0;
        this.ultima = paginaActual >= (totalPaginas - 1) || totalPaginas == 0;
    }
    
    /**
     * Constructor usando PageRequest
     * 
     * @param contenido Lista de elementos
     * @param totalElementos Total de elementos sin paginar
     * @param pageRequest PageRequest usado para la consulta
     */
    public PageResponse(List<T> contenido, long totalElementos, PageRequest pageRequest) {
        this(contenido, pageRequest.getPagina(), pageRequest.getTamano(), totalElementos);
    }
    
    /**
     * Constructor usando Page de Spring Data
     * 
     * @param contenido Lista de elementos
     * @param totalElementos Total de elementos sin paginar
     * @param paginaActual Página actual
     * @param tamano Tamaño de la página
     */
    public PageResponse(List<T> contenido, long totalElementos, int paginaActual, int tamano) {
        this(contenido, paginaActual, tamano, totalElementos);
    }
    
    public List<T> getContenido() {
        return contenido;
    }
    
    public void setContenido(List<T> contenido) {
        this.contenido = contenido;
    }
    
    public int getPaginaActual() {
        return paginaActual;
    }
    
    public void setPaginaActual(int paginaActual) {
        this.paginaActual = paginaActual;
    }
    
    public int getTamano() {
        return tamano;
    }
    
    public void setTamano(int tamano) {
        this.tamano = tamano;
    }
    
    public long getTotalElementos() {
        return totalElementos;
    }
    
    public void setTotalElementos(long totalElementos) {
        this.totalElementos = totalElementos;
        this.totalPaginas = tamano > 0 ? (int) Math.ceil((double) totalElementos / tamano) : 0;
        this.ultima = paginaActual >= (totalPaginas - 1) || totalPaginas == 0;
    }
    
    public int getTotalPaginas() {
        return totalPaginas;
    }
    
    public void setTotalPaginas(int totalPaginas) {
        this.totalPaginas = totalPaginas;
    }
    
    public boolean isPrimera() {
        return primera;
    }
    
    public void setPrimera(boolean primera) {
        this.primera = primera;
    }
    
    public boolean isUltima() {
        return ultima;
    }
    
    public void setUltima(boolean ultima) {
        this.ultima = ultima;
    }
    
    /**
     * Verifica si tiene contenido
     * 
     * @return true si tiene elementos, false si no
     */
    public boolean tieneContenido() {
        return contenido != null && !contenido.isEmpty();
    }
    
    /**
     * Obtiene la página siguiente (si existe)
     * 
     * @return Número de página siguiente o null si es la última
     */
    public Integer getPaginaSiguiente() {
        return ultima ? null : paginaActual + 1;
    }
    
    /**
     * Obtiene la página anterior (si existe)
     * 
     * @return Número de página anterior o null si es la primera
     */
    public Integer getPaginaAnterior() {
        return primera ? null : paginaActual - 1;
    }
}

