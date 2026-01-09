package co.edu.poli.productos.adapters.in.graphql;

import java.math.BigDecimal;

/**
 * Input para mutations GraphQL.
 * Se usan campos públicos para que MicroProfile GraphQL los mapee fácilmente.
 */
public class ProductoInput {
    public String nombre;
    public String descripcion;
    public BigDecimal precio;
}
