
package com.uniajc.logistics.state;

import java.util.Objects;

public class PedidoPendiente implements EstadoPedido {

    @Override
    public void pagar(ContextoPedido pedido) {

        Objects.requireNonNull(pedido, "El pedido es obligatorio");

        System.out.println("El pedido ha sido pagado.");

        pedido.cambiarEstado(new PedidoPagado());
    }

    @Override
    public void preparar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "No se puede preparar un pedido sin pagar."
        );
    }

    @Override
    public void enviar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "No se puede enviar un pedido pendiente."
        );
    }

    @Override
    public void entregar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "No se puede entregar un pedido pendiente."
        );
    }

    @Override
    public void cancelar(ContextoPedido pedido) {

        Objects.requireNonNull(pedido, "El pedido es obligatorio");

        System.out.println("El pedido ha sido cancelado.");

        pedido.cambiarEstado(new PedidoCancelado());
    }

    @Override
    public String obtenerNombre() {
        return "Pendiente";
    }

    @Override
    public void validarCambioEstrategiaEnvio() {
        // El pedido pendiente permite cambiar el tipo de envío.
    }
}
