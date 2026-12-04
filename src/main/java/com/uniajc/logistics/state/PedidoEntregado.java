
package com.uniajc.logistics.state;

public class PedidoEntregado implements EstadoPedido {

    @Override
    public void pagar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido ya fue entregado."
        );
    }

    @Override
    public void preparar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido ya fue entregado."
        );
    }

    @Override
    public void enviar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido ya fue entregado."
        );
    }

    @Override
    public void entregar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido ya se encuentra entregado."
        );
    }

    @Override
    public void cancelar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "No se puede cancelar un pedido entregado."
        );
    }

    @Override
    public String obtenerNombre() {
        return "Entregado";
    }

    @Override
    public void validarCambioEstrategiaEnvio() {
        throw new IllegalStateException(
                "No se puede cambiar el envío de un pedido entregado."
        );
    }
}
