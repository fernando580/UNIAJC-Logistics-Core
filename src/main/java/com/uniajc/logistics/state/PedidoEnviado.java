
package com.uniajc.logistics.state;

import java.util.Objects;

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

        Objects.requireNonNull(pedido, "El pedido es obligatorio");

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

    @Override
    public void validarCambioEstrategiaEnvio() {
        throw new IllegalStateException(
                "No se puede cambiar el envío de un pedido que ya fue enviado."
        );
    }
}
