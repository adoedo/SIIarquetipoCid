package arsii.negocio.proyecto.util.comun.contexto;

/**
 * Contexto para almacenar información de requests Feign
 * Usa ThreadLocal para mantener información por request
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-05
 */
public class FeignRequestContext {
    
    private static final ThreadLocal<String> currentUrl = new ThreadLocal<>();
    private static final ThreadLocal<String> currentData = new ThreadLocal<>();
    private static final ThreadLocal<String> currentMethod = new ThreadLocal<>();
    
    /**
     * Establece la URL de la request actual
     */
    public static void setCurrentUrl(String url) {
        currentUrl.set(url);
    }
    
    /**
     * Establece los datos enviados en la request actual
     */
    public static void setCurrentData(String data) {
        currentData.set(data);
    }
    
    /**
     * Establece el método HTTP de la request actual
     */
    public static void setCurrentMethod(String method) {
        currentMethod.set(method);
    }
    
    /**
     * Obtiene la URL de la request actual
     */
    public static String getCurrentUrl() {
        return currentUrl.get();
    }
    
    /**
     * Obtiene los datos enviados en la request actual
     */
    public static String getCurrentData() {
        return currentData.get();
    }
    
    /**
     * Obtiene el método HTTP de la request actual
     */
    public static String getCurrentMethod() {
        return currentMethod.get();
    }
    
    /**
     * Limpia el contexto actual
     */
    public static void clear() {
        currentUrl.remove();
        currentData.remove();
        currentMethod.remove();
    }
}

