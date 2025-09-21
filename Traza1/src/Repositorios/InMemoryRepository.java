package Repositorios;

import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryRepository<T> {
    protected Map<Long, T> data = new HashMap<>();
    protected AtomicLong idGenerator = new AtomicLong();

    //Métodos

    //Guardar entidad y asignarle un id único
    public T save(T entity) {
        long id = idGenerator.incrementAndGet(); //Genera el id
        try {
            //Se usa reflection
            entity.getClass().getMethod("setId", Long.class).invoke(entity, id);
        } catch (Exception e) {
            e.printStackTrace(); //Encuentra cualquier error de reflection
        }
        data.put(id, entity);
        return entity;
    }

    //Buscar una entidad mediante su id
    public Optional<T> findById(Long id) {
        return Optional.ofNullable(data.get(id)); //Devuelve Optional vacío si no existe
    }

    //Listar todas las entidades guardadas
    public List<T> findAll() {
        return new ArrayList<>(data.values());
    }

    //Actualizar una entidad existente buscando por id
    public Optional<T> genericUpdate(Long id, T updatedEntity) {
        if (!data.containsKey(id)) {
            return Optional.empty(); //Se devuelve vacío si no existe el id
        }
        try {
            // Mantener el mismo id
            updatedEntity.getClass().getMethod("setId", Long.class).invoke(updatedEntity, id);
            data.put(id, updatedEntity); //Reemplazamos
            return Optional.of(updatedEntity); //Se devuelve la entidad actualizada
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    //Eliminar una entidad mediante su id
    public Optional<T> genericDelete(Long id) {
        if (!data.containsKey(id)) {
            return Optional.empty(); //Se devuelve vacío si no existe
        }
        return Optional.ofNullable(data.remove(id)); //Removemos y devolvemos la entidad eliminada
    }

    // Buscar entidades mediante un campo específico
    public List<T> genericFindByField(String fieldName, Object value) {
        List<T> results = new ArrayList<>();
        try {
            for (T entity : data.values()) {
                Method getFieldMethod = entity.getClass().getMethod("get" + capitalize(fieldName));
                Object fieldValue = getFieldMethod.invoke(entity);
                //Comparamos el valor del campo con el valor buscado
                if (fieldValue != null && fieldValue.equals(value)) {
                    results.add(entity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return results; //Devuelve las coincidencias
    }

    private String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
