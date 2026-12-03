
package com.uniajc.logistics.state;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstadoPedidoTest {

    @Test
    void pedidoDebeIniciarPendiente() {
        ContextoPedido pedido = new ContextoPedido();

        assertEquals("Pendiente", pedido.obtenerNombreEstado());
    }

    @Test
    void pedidoPuedePasarDePendienteAPagado() {
        ContextoPedido pedido = new ContextoPedido();

        pedido.pagar();

        assertEquals("Pagado", pedido.obtenerNombreEstado());
    }

    @Test
    void pedidoPuedePasarAPreparacion() {
        ContextoPedido pedido = new ContextoPedido();

        pedido.pagar();
        pedido.preparar();

        assertEquals("En preparación", pedido.obtenerNombreEstado());
    }

    @Test
    void pedidoPuedeSerEnviadoYEntregado() {
        ContextoPedido pedido = new ContextoPedido();

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        assertEquals("Entregado", pedido.obtenerNombreEstado());
    }

    @Test
    void noSePuedeEnviarUnPedidoPendiente() {
        ContextoPedido pedido = new ContextoPedido();

        assertThrows(
                IllegalStateException.class,
                pedido::enviar
        );

        assertEquals("Pendiente", pedido.obtenerNombreEstado());
    }

    @Test
    void pedidoPuedeSerCancelado() {
        ContextoPedido pedido = new ContextoPedido();

        pedido.cancelar();

        assertEquals("Cancelado", pedido.obtenerNombreEstado());
    }
}
