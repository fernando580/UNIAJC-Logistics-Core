
package com.uniajc.logistics.state;

public class PedidoPagado implements EstadoPedido {

    @Override
    public void pagar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido ya se encuentra pagado."
        );
    }

    @Override
    public void preparar(ContextoPedido pedido) {
        System.out.println("El pedido está en preparación.");
        pedido.cambiarEstado(new PedidoEnPreparacion());
    }

    @Override
    public void enviar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido debe prepararse antes de enviarse."
        );
    }

    @Override
    public void entregar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido debe enviarse antes de entregarse."
        );
    }

    @Override
    public void cancelar(ContextoPedido pedido) {
        System.out.println("El pedido pagado ha sido cancelado.");
        pedido.cambiarEstado(new PedidoCancelado());
    }

    @Override
    public String obtenerNombre() {
        return "Pagado";
    }
}
