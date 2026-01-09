package co.edu.poli.productos.adapters.in.graphql;

import java.math.BigDecimal;

public record ProductoDTO(
        String id,
        String nombre,
        String descripcion,
        BigDecimal precio
) {

}
