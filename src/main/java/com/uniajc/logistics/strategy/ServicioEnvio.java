
package com.uniajc.logistics.strategy;

import java.math.BigDecimal;

public class ServicioEnvio {

    private EstrategiaEnvio estrategia;

    public ServicioEnvio(EstrategiaEnvio estrategia) {
        this.estrategia = estrategia;
    }

    public void cambiarEstrategia(EstrategiaEnvio nuevaEstrategia) {
        this.estrategia = nuevaEstrategia;
    }

    public BigDecimal calcularCosto(BigDecimal montoPedido) {
        return estrategia.calcularCosto(montoPedido);
    }

    public String obtenerTipoEnvio() {
        return estrategia.obtenerNombre();
    }
}
