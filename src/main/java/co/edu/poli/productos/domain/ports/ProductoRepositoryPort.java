package co.edu.poli.productos.domain.ports;

import co.edu.poli.productos.domain.model.Producto;
import io.smallrye.mutiny.Uni;

import java.util.List;
import java.util.Optional;

public interface ProductoRepositoryPort {
    Uni<Producto> create(Producto producto);
    Uni<Optional<Producto>> findById(String id);
    Uni<List<Producto>> findAll();
    Uni<Optional<Producto>> findByNombre(String nombre);
    Uni<Producto> update(String id, Producto producto);
    Uni<Boolean> deleteById(String id);
}
