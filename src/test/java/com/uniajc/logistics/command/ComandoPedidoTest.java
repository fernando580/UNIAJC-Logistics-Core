
package com.uniajc.logistics.command;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ComandoPedidoTest {

    @Test
    void debeAplicarYDeshacerDescuento() {

        AplicarDescuentoCommand comando =
                new AplicarDescuentoCommand(
                        new BigDecimal("100000"),
                        new BigDecimal("10000")
                );

        comando.ejecutar();

        assertEquals(
                new BigDecimal("90000"),
                comando.obtenerMontoActual()
        );

        comando.deshacer();

        assertEquals(
                new BigDecimal("100000"),
                comando.obtenerMontoActual()
        );
    }

    @Test
    void debeCambiarYDeshacerDireccion() {

        CambiarDireccionCommand comando =
                new CambiarDireccionCommand(
                        "Cali",
                        "Bogota"
                );

        comando.ejecutar();

        assertEquals(
                "Bogota",
                comando.obtenerDireccionActual()
        );

        comando.deshacer();

        assertEquals(
                "Cali",
                comando.obtenerDireccionActual()
        );
    }

    @Test
    void debeDeshacerUltimoComandoEjecutado() {

        AplicarDescuentoCommand comando =
                new AplicarDescuentoCommand(
                        new BigDecimal("100000"),
                        new BigDecimal("10000")
                );

        InvocadorPedido invocador = new InvocadorPedido();

        invocador.ejecutarComando(comando);

        assertEquals(
                new BigDecimal("90000"),
                comando.obtenerMontoActual()
        );

        invocador.deshacerUltimoComando();

        assertEquals(
                new BigDecimal("100000"),
                comando.obtenerMontoActual()
        );
    }

    @Test
    void noDebeDeshacerComandoDespuesDelEnvio() {

        AplicarDescuentoCommand comando =
                new AplicarDescuentoCommand(
                        new BigDecimal("100000"),
                        new BigDecimal("10000")
                );

        InvocadorPedido invocador = new InvocadorPedido();

        invocador.ejecutarComando(comando);

        invocador.bloquearDeshacer();

        invocador.deshacerUltimoComando();

        assertEquals(
                new BigDecimal("90000"),
                comando.obtenerMontoActual()
        );
    }
}
