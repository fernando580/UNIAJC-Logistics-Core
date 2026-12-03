
package com.uniajc.logistics.command;

import java.math.BigDecimal;

public class AplicarDescuentoCommand implements ComandoPedido {

    private BigDecimal montoActual;
    private final BigDecimal descuento;
    private BigDecimal montoAnterior;

    public AplicarDescuentoCommand(
            BigDecimal montoActual,
            BigDecimal descuento) {

        this.montoActual = montoActual;
        this.descuento = descuento;
    }

    @Override
    public void ejecutar() {
        montoAnterior = montoActual;
        montoActual = montoActual.subtract(descuento);
    }

    @Override
    public void deshacer() {
        if (montoAnterior != null) {
            montoActual = montoAnterior;
        }
    }

    public BigDecimal obtenerMontoActual() {
        return montoActual;
    }
}

