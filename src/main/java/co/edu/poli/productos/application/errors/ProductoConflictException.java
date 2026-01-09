package co.edu.poli.productos.application.errors;

import io.smallrye.graphql.api.ErrorCode;

@ErrorCode("PRODUCTO_CONFLICT")
public class ProductoConflictException extends RuntimeException {
    public ProductoConflictException(String message) {
        super(message);
    }
}
