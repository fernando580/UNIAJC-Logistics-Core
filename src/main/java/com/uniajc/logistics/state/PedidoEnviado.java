
package com.uniajc.logistics.state;

public class PedidoEnviado implements EstadoPedido {

    @Override
    public void pagar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido ya fue pagado."
        );
    }

    @Override
    public void preparar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido ya fue preparado y enviado."
        );
    }

    @Override
    public void enviar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "El pedido ya fue enviado."
        );
    }

    @Override
    public void entregar(ContextoPedido pedido) {
        System.out.println("El pedido ha sido entregado.");
        pedido.cambiarEstado(new PedidoEntregado());
    }

    @Override
    public void cancelar(ContextoPedido pedido) {
        throw new IllegalStateException(
                "No se puede cancelar un pedido que ya fue enviado."
        );
    }

    @Override
    public String obtenerNombre() {
        return "Enviado";
    }
}
