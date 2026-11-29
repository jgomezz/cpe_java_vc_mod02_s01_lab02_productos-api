package pe.edu.tecsup.productosapi.repository;

import org.springframework.stereotype.Repository;
import pe.edu.tecsup.productosapi.model.Producto;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ProductoRepository {

    private final Map<Long, Producto> datos = new ConcurrentHashMap<>();
    private final AtomicLong secuencia = new AtomicLong();

    /**
     * Guarda un producto en el repositorio
     *
     * @param producto el producto a guardar
     * @return el producto guardado
     */
    public Producto save(Producto producto) {

        if (producto.getId() == null) {
            producto.setId(secuencia.incrementAndGet());
        }
        datos.put(producto.getId(), producto);
        return producto;
    }

    /**
     *
     * @return
     */
    public List<Producto> findAll() {
        return new ArrayList<>(datos.values());
    }

    public Optional<Producto> findById(Long id) {
        return Optional.ofNullable(datos.get(id));
    }

    public boolean existsById(Long id) {
        return datos.containsKey(id);
    }

    public void deleteById(Long id) {
        datos.remove(id);
    }

}
