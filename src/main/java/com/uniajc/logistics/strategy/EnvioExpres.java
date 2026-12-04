
package com.uniajc.logistics.strategy;

import java.math.BigDecimal;

public class EnvioExpres implements EstrategiaEnvio {

    private final BigDecimal tarifaBase;
    private final BigDecimal cargoPrioridad;

    public EnvioExpres(
            BigDecimal tarifaBase,
            BigDecimal cargoPrioridad) {

        this.tarifaBase = tarifaBase;
        this.cargoPrioridad = cargoPrioridad;
    }

    @Override
    public BigDecimal calcularCosto(BigDecimal montoPedido) {

        return tarifaBase
                .multiply(new BigDecimal("1.8"))
                .add(cargoPrioridad);
    }

    @Override
    public String obtenerNombre() {
        return "Envío exprés";
    }
}
