package com.uniajc.logistics.observer;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PedidoObservableTest {

    @Test
    void debeNotificarCambiosDeEstadoYRegistrarAuditoria() {

        ByteArrayOutputStream salida =
                new ByteArrayOutputStream();

        PrintStream salidaOriginal = System.out;

        try {
            System.setOut(new PrintStream(salida));

            PedidoObservable pedido = new PedidoObservable();

            pedido.agregarObservador(new ClientNotifier());
            pedido.agregarObservador(new AuditLogger());
            pedido.agregarObservadorPago(new WarehouseListener());

            CambioEstadoPedido preparacion =
                    new CambioEstadoPedido(
                            "Pagado",
                            "En preparación",
                            LocalDateTime.now()
                    );

            CambioEstadoPedido pago =
                    new CambioEstadoPedido(
                            "Pendiente",
                            "Pagado",
                            LocalDateTime.now()
                    );

            pedido.notificarCambioEstado(preparacion);
            pedido.notificarCambioEstado(pago);
            pedido.notificarPedidoPagado(pago);

        } finally {
            System.setOut(salidaOriginal);
        }

        String resultado = salida.toString();

        assertTrue(
                resultado.contains("Notificación al cliente")
        );

        assertTrue(
                resultado.contains("Aviso al almacén")
        );

        assertTrue(
                resultado.contains("Registro de auditoría")
        );

        assertTrue(
                resultado.contains("Estado anterior: Pendiente")
        );

        assertTrue(
                resultado.contains("Estado nuevo: Pagado")
        );

        assertTrue(
                resultado.contains("Fecha y hora:")
        );
    }
}