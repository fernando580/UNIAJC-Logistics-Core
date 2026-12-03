
package com.uniajc.logistics.state;

public class PedidoEnPreparacion implements EstadoPedido {

    @Override
    public void pagar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido ya fue pagado."
        );
    }

    @Override
    public void preparar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido ya está en preparación."
        );
    }

    @Override
    public void enviar(ContextoPedido pedido) {
        System.out.println("El pedido ha sido enviado.");
        pedido.cambiarEstado(new PedidoEnviado());
    }

    @Override
    public void entregar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido debe enviarse antes de entregarse."
        );
    }

    @Override
    public void cancelar(ContextoPedido pedido) {
        System.out.println("El pedido en preparación ha sido cancelado.");
        pedido.cambiarEstado(new PedidoCancelado());
    }

    @Override
    public String obtenerNombre() {
        return "En preparación";
    }
}
