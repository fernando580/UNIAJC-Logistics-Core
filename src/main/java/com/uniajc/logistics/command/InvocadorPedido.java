package com.uniajc.logistics.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class InvocadorPedido {

    private final Deque<ComandoPedido> historial =
            new ArrayDeque<>();

    private boolean deshacerPermitido = true;

    public void ejecutarComando(ComandoPedido comando) {

        comando.ejecutar();

        historial.push(comando);
    }

    public ComandoPedido deshacerUltimoComando() {

        if (!deshacerPermitido) {
            return null;
        }

        if (historial.isEmpty()) {
            return null;
        }

        ComandoPedido comando = historial.pop();

        comando.deshacer();

        return comando;
    }

    public void bloquearDeshacer() {

        deshacerPermitido = false;
    }
}