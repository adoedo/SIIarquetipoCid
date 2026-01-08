package arsii.negocio.proyecto.util.mapeoGenerico;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Mapper genérico para convertir entre entidades, DTOs y otros objetos
 * Utiliza reflexión para mapeo automático basado en nombres de campos
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 * @since 2025-01-15
 */
public class GenericMapper {

    // Cache de campos para mejorar performance
    private static final Map<String, Field[]> fieldCache = new ConcurrentHashMap<>();

    /**
     * Mapea un objeto fuente a un objeto destino (nueva instancia)
     * Mapea campos con el mismo nombre y tipo compatible
     * 
     * @param fuente Objeto fuente
     * @param claseDestino Clase del objeto destino
     * @param <T> Tipo del objeto destino
     * @return Nueva instancia del objeto destino con datos mapeados
     */
    public static <T> T map(Object fuente, Class<T> claseDestino) {
        if (fuente == null) {
            return null;
        }
        
        try {
            T destino = claseDestino.getDeclaredConstructor().newInstance();
            map(fuente, destino);
            return destino;
        } catch (InstantiationException | IllegalAccessException | 
                 NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException("Error al crear instancia de " + claseDestino.getName(), e);
        }
    }

    /**
     * Mapea un objeto fuente a un objeto destino existente
     * Mapea campos con el mismo nombre y tipo compatible
     * 
     * @param fuente Objeto fuente
     * @param destino Objeto destino (será modificado)
     */
    public static void map(Object fuente, Object destino) {
        if (fuente == null || destino == null) {
            return;
        }

        Field[] camposFuente = getFields(fuente.getClass());
        Field[] camposDestino = getFields(destino.getClass());

        for (Field campoDestino : camposDestino) {
            try {
                campoDestino.setAccessible(true);
                
                // Buscar campo con el mismo nombre en la fuente
                Field campoFuente = findField(camposFuente, campoDestino.getName());
                
                if (campoFuente != null) {
                    campoFuente.setAccessible(true);
                    Object valor = campoFuente.get(fuente);
                    
                    // Solo mapear si el valor no es null y los tipos son compatibles
                    if (valor != null && isTypeCompatible(campoFuente.getType(), campoDestino.getType())) {
                        campoDestino.set(destino, valor);
                    }
                }
            } catch (IllegalAccessException e) {
                // Ignorar campos inaccesibles
            }
        }
    }

    /**
     * Mapea una lista de objetos fuente a una lista de objetos destino
     * 
     * @param fuente Lista de objetos fuente
     * @param claseDestino Clase del objeto destino
     * @param <T> Tipo del objeto destino
     * @return Lista de objetos destino mapeados
     */
    public static <T> List<T> mapList(List<?> fuente, Class<T> claseDestino) {
        if (fuente == null) {
            return new ArrayList<>();
        }

        List<T> resultado = new ArrayList<>();
        for (Object item : fuente) {
            T mapeado = map(item, claseDestino);
            if (mapeado != null) {
                resultado.add(mapeado);
            }
        }
        return resultado;
    }

    /**
     * Mapea solo los campos especificados
     * 
     * @param fuente Objeto fuente
     * @param destino Objeto destino
     * @param campos Nombres de los campos a mapear
     */
    public static void mapOnly(Object fuente, Object destino, String... campos) {
        if (fuente == null || destino == null || campos == null || campos.length == 0) {
            return;
        }

        Field[] camposFuente = getFields(fuente.getClass());
        Field[] camposDestino = getFields(destino.getClass());

        for (String nombreCampo : campos) {
            try {
                Field campoDestino = findField(camposDestino, nombreCampo);
                if (campoDestino != null) {
                    campoDestino.setAccessible(true);
                    
                    Field campoFuente = findField(camposFuente, nombreCampo);
                    if (campoFuente != null) {
                        campoFuente.setAccessible(true);
                        Object valor = campoFuente.get(fuente);
                        
                        if (valor != null && isTypeCompatible(campoFuente.getType(), campoDestino.getType())) {
                            campoDestino.set(destino, valor);
                        }
                    }
                }
            } catch (IllegalAccessException e) {
                // Ignorar campos inaccesibles
            }
        }
    }

    /**
     * Mapea excluyendo los campos especificados
     * 
     * @param fuente Objeto fuente
     * @param destino Objeto destino
     * @param camposExcluidos Nombres de los campos a excluir del mapeo
     */
    public static void mapExcluding(Object fuente, Object destino, String... camposExcluidos) {
        if (fuente == null || destino == null) {
            return;
        }

        Field[] camposFuente = getFields(fuente.getClass());
        Field[] camposDestino = getFields(destino.getClass());

        for (Field campoDestino : camposDestino) {
            try {
                // Saltar si el campo está en la lista de exclusión
                if (contains(camposExcluidos, campoDestino.getName())) {
                    continue;
                }

                campoDestino.setAccessible(true);
                
                Field campoFuente = findField(camposFuente, campoDestino.getName());
                if (campoFuente != null) {
                    campoFuente.setAccessible(true);
                    Object valor = campoFuente.get(fuente);
                    
                    if (valor != null && isTypeCompatible(campoFuente.getType(), campoDestino.getType())) {
                        campoDestino.set(destino, valor);
                    }
                }
            } catch (IllegalAccessException e) {
                // Ignorar campos inaccesibles
            }
        }
    }

    /**
     * Mapea solo campos no nulos de la fuente
     * 
     * @param fuente Objeto fuente
     * @param destino Objeto destino
     */
    public static void mapNonNull(Object fuente, Object destino) {
        if (fuente == null || destino == null) {
            return;
        }

        Field[] camposFuente = getFields(fuente.getClass());
        Field[] camposDestino = getFields(destino.getClass());

        for (Field campoDestino : camposDestino) {
            try {
                campoDestino.setAccessible(true);
                
                Field campoFuente = findField(camposFuente, campoDestino.getName());
                if (campoFuente != null) {
                    campoFuente.setAccessible(true);
                    Object valor = campoFuente.get(fuente);
                    
                    // Solo mapear si el valor no es null
                    if (valor != null && isTypeCompatible(campoFuente.getType(), campoDestino.getType())) {
                        Object valorDestino = campoDestino.get(destino);
                        // Solo sobrescribir si el destino es null
                        if (valorDestino == null) {
                            campoDestino.set(destino, valor);
                        }
                    }
                }
            } catch (IllegalAccessException e) {
                // Ignorar campos inaccesibles
            }
        }
    }

    // MÉTODOS PRIVADOS AUXILIARES

    /**
     * Obtiene todos los campos de una clase (incluyendo heredados)
     * Con cache para mejorar performance
     */
    private static Field[] getFields(Class<?> clazz) {
        String cacheKey = clazz.getName();
        return fieldCache.computeIfAbsent(cacheKey, k -> {
            List<Field> fields = new ArrayList<>();
            Class<?> currentClass = clazz;
            
            while (currentClass != null && currentClass != Object.class) {
                Field[] declaredFields = currentClass.getDeclaredFields();
                for (Field field : declaredFields) {
                    // Excluir campos estáticos y sintéticos
                    if (!java.lang.reflect.Modifier.isStatic(field.getModifiers()) && 
                        !field.isSynthetic()) {
                        fields.add(field);
                    }
                }
                currentClass = currentClass.getSuperclass();
            }
            
            return fields.toArray(new Field[0]);
        });
    }

    /**
     * Busca un campo por nombre en un array de campos
     */
    private static Field findField(Field[] campos, String nombre) {
        for (Field campo : campos) {
            if (campo.getName().equals(nombre)) {
                return campo;
            }
        }
        return null;
    }

    /**
     * Verifica si dos tipos son compatibles para mapeo
     */
    private static boolean isTypeCompatible(Class<?> tipoFuente, Class<?> tipoDestino) {
        // Mismo tipo
        if (tipoFuente.equals(tipoDestino)) {
            return true;
        }
        
        // Tipo destino es superclase o implementa la interfaz del tipo fuente
        if (tipoDestino.isAssignableFrom(tipoFuente)) {
            return true;
        }
        
        // Tipos primitivos y sus wrappers
        if (isPrimitiveWrapper(tipoFuente, tipoDestino)) {
            return true;
        }
        
        return false;
    }

    /**
     * Verifica si dos tipos son primitivo y wrapper (ej: int e Integer)
     */
    private static boolean isPrimitiveWrapper(Class<?> tipo1, Class<?> tipo2) {
        Map<Class<?>, Class<?>> primitiveWrapperMap = Map.of(
            int.class, Integer.class,
            long.class, Long.class,
            double.class, Double.class,
            float.class, Float.class,
            boolean.class, Boolean.class,
            byte.class, Byte.class,
            short.class, Short.class,
            char.class, Character.class
        );
        
        return primitiveWrapperMap.get(tipo1) == tipo2 || 
               primitiveWrapperMap.get(tipo2) == tipo1;
    }

    /**
     * Verifica si un array contiene un elemento
     */
    private static boolean contains(String[] array, String elemento) {
        if (array == null || elemento == null) {
            return false;
        }
        for (String item : array) {
            if (elemento.equals(item)) {
                return true;
            }
        }
        return false;
    }
}

