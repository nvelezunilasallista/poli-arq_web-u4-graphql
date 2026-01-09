package co.edu.poli.productos.adapters.in.graphql;

import co.edu.poli.productos.application.usecase.ProductoService;
import co.edu.poli.productos.domain.model.Producto;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import org.eclipse.microprofile.graphql.*;

import java.util.List;

@GraphQLApi
public class ProductoGraphQLApi {

    @Inject
    ProductoService service;

    @Query("producto")
    public Uni<ProductoDTO> producto(@Name("id") String id) {
        return service.obtenerPorId(id).map(this::toDto);
    }

    @Query("productos")
    public Uni<List<ProductoDTO>> productos() {
        return service.listar().map(list -> list.stream().map(this::toDto).toList());
    }

    @Mutation("crearProducto")
    public Uni<ProductoDTO> crearProducto(@Name("input") ProductoInput input) {
        return service.crear(input.nombre, input.descripcion, input.precio).map(this::toDto);
    }

    @Mutation("actualizarProducto")
    public Uni<ProductoDTO> actualizarProducto(@Name("id") String id, @Name("input") ProductoInput input) {
        return service.actualizar(id, input.nombre, input.descripcion, input.precio).map(this::toDto);
    }

    @Mutation("eliminarProducto")
    public Uni<Boolean> eliminarProducto(@Name("id") String id) {
        return service.eliminar(id);
    }

    private ProductoDTO toDto(Producto p) {
        return new ProductoDTO(p.id(), p.nombre(), p.descripcion(), p.precio());
    }
}
