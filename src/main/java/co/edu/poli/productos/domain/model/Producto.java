package co.edu.poli.productos.domain.model;

import java.math.BigDecimal;

/**
 * Modelo de dominio (hexagonal): sin anotaciones de infraestructura.
 */
public record Producto(
        String id,
        String nombre,
        String descripcion,
        BigDecimal precio
) {}
