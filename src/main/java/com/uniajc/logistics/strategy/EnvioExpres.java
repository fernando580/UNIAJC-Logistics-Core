
package com.uniajc.logistics.strategy;

import java.math.BigDecimal;

public class EnvioExpres implements EstrategiaEnvio {

    @Override
    public BigDecimal calcularCosto(BigDecimal montoPedido) {
        return new BigDecimal("20000");
    }

    @Override
    public String obtenerNombre() {
        return "Envío exprés";
    }
}
