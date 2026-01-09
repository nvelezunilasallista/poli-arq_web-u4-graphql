package co.edu.poli.productos.application.errors;

import io.smallrye.graphql.api.ErrorCode;

@ErrorCode("INFRA_ERROR")
public class InfrastructureException extends RuntimeException {
    public InfrastructureException(String message, Throwable cause) {
        super(message, cause);
    }
}
