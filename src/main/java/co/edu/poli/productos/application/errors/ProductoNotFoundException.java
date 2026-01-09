package co.edu.poli.productos.application.errors;

import io.smallrye.graphql.api.ErrorCode;

@ErrorCode("PRODUCTO_NOT_FOUND")
public class ProductoNotFoundException extends RuntimeException {
    public ProductoNotFoundException(String id) {
        super("Producto no encontrado: " + id);
    }
}
