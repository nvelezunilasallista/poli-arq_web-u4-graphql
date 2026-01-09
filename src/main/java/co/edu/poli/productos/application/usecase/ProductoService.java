package co.edu.poli.productos.application.usecase;

import co.edu.poli.productos.application.errors.*;
import co.edu.poli.productos.domain.model.Producto;
import co.edu.poli.productos.domain.ports.ProductoRepositoryPort;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class ProductoService {

    @Inject
    ProductoRepositoryPort repo;

    public Uni<Producto> crear(String nombre, String descripcion, BigDecimal precio) {
        validar(nombre, precio);

        return repo.findByNombre(nombre.trim())
                .onItem().transformToUni(opt -> {
                    if (opt.isPresent()) {
                        return Uni.createFrom().failure(
                                new ProductoConflictException("Ya existe un producto con nombre: " + nombre)
                        );
                    }
                    Producto nuevo = new Producto(null, nombre.trim(), descripcion, precio);
                    return repo.create(nuevo);
                })
                .onFailure().transform(t -> (t instanceof RuntimeException) ? t
                        : new InfrastructureException("Fallo creando producto", t));
    }

    public Uni<Producto> obtenerPorId(String id) {
        if (id == null || id.isBlank()) {
            return Uni.createFrom().failure(new ProductoValidationException("El id es obligatorio"));
        }

        return repo.findById(id.trim())
                .onItem().transform(opt -> opt.orElseThrow(() -> new ProductoNotFoundException(id)))
                .onFailure().transform(t -> (t instanceof RuntimeException) ? t
                        : new InfrastructureException("Fallo consultando producto", t));
    }

    public Uni<List<Producto>> listar() {
        return repo.findAll()
                .onFailure().transform(t -> new InfrastructureException("Fallo listando productos", t));
    }

    public Uni<Producto> actualizar(String id, String nombre, String descripcion, BigDecimal precio) {
        if (id == null || id.isBlank()) {
            return Uni.createFrom().failure(new ProductoValidationException("El id es obligatorio"));
        }
        validar(nombre, precio);

        Producto actualizado = new Producto(id.trim(), nombre.trim(), descripcion, precio);

        return repo.update(id.trim(), actualizado)
                .onFailure().transform(t -> (t instanceof RuntimeException) ? t
                        : new InfrastructureException("Fallo actualizando producto", t));
    }

    public Uni<Boolean> eliminar(String id) {
        if (id == null || id.isBlank()) {
            return Uni.createFrom().failure(new ProductoValidationException("El id es obligatorio"));
        }

        return repo.deleteById(id.trim())
                .onItem().transform(deleted -> {
                    if (!deleted) throw new ProductoNotFoundException(id);
                    return true;
                })
                .onFailure().transform(t -> (t instanceof RuntimeException) ? t
                        : new InfrastructureException("Fallo eliminando producto", t));
    }

    private void validar(String nombre, BigDecimal precio) {
        if (nombre == null || nombre.isBlank()) {
            throw new ProductoValidationException("El nombre es obligatorio");
        }
        if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ProductoValidationException("El precio debe ser mayor que 0");
        }
    }
}
