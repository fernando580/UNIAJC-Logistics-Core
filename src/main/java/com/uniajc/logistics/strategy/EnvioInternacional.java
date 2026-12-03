
package com.uniajc.logistics.strategy;

import java.math.BigDecimal;

public class EnvioInternacional implements EstrategiaEnvio {

    @Override
    public BigDecimal calcularCosto(BigDecimal montoPedido) {
        return new BigDecimal("50000");
    }

    @Override
    public String obtenerNombre() {
        return "Envío internacional";
    }
}
