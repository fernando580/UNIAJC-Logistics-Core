
package com.uniajc.logistics.strategy;

import java.math.BigDecimal;

public class EnvioEstandar implements EstrategiaEnvio {

    @Override
    public BigDecimal calcularCosto(BigDecimal montoPedido) {
        return new BigDecimal("10000");
    }

    @Override
    public String obtenerNombre() {
        return "Envío estándar";
    }
}

