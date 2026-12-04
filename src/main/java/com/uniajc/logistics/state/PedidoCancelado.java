
package com.uniajc.logistics.state;

public class PedidoCancelado implements EstadoPedido {

    @Override
    public void pagar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "No se puede pagar un pedido cancelado."
        );
    }

    @Override
    public void preparar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "No se puede preparar un pedido cancelado."
        );
    }

    @Override
    public void enviar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "No se puede enviar un pedido cancelado."
        );
    }

    @Override
    public void entregar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "No se puede entregar un pedido cancelado."
        );
    }

    @Override
    public void cancelar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido ya se encuentra cancelado."
        );
    }

    @Override
    public String obtenerNombre() {
        return "Cancelado";
    }

    @Override
    public void validarCambioEstrategiaEnvio() {
        throw new IllegalStateException(
                "No se puede cambiar el envío de un pedido cancelado."
        );
    }
}
