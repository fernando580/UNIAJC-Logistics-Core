
package com.uniajc.logistics.model;

import java.math.BigDecimal;
import java.util.Map;

public record Pedido(
        String id,
        Map<String, Integer> productos,
        BigDecimal montoTotal,
        boolean clienteConHistorial,
        String destino
) {
    public Pedido {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID del pedido es obligatorio");
        }

        if (productos == null || productos.isEmpty()) {
            throw new IllegalArgumentException("El pedido debe contener productos");
        }

        if (montoTotal == null || montoTotal.signum() < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }

        if (destino == null || destino.isBlank()) {
            throw new IllegalArgumentException("El destino es obligatorio");
        }

        productos = Map.copyOf(productos);

        productos.forEach((producto, cantidad) -> {
            if (producto == null || producto.isBlank()
                    || cantidad == null || cantidad <= 0) {
                throw new IllegalArgumentException(
                        "Los productos y cantidades deben ser válidos"
                );
            }
        });
    }
}
