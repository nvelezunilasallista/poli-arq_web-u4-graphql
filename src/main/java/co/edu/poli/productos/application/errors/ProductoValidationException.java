package co.edu.poli.productos.application.errors;

import io.smallrye.graphql.api.ErrorCode;

@ErrorCode("PRODUCTO_VALIDATION")
public class ProductoValidationException extends RuntimeException {
    public ProductoValidationException(String message) {
        super(message);
    }
}
