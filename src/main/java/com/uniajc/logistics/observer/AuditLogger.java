package com.uniajc.logistics.observer;

import java.time.format.DateTimeFormatter;

public class AuditLogger implements ObservadorPedido {

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    @Override
    public void actualizar(CambioEstadoPedido cambio) {

        System.out.println("Registro de auditoría:");
        System.out.println(
                "Fecha y hora: "
                        + cambio.fechaHora().format(FORMATO)
        );
        System.out.println(
                "Estado anterior: " + cambio.estadoAnterior()
        );
        System.out.println(
                "Estado nuevo: " + cambio.estadoNuevo()
        );
    }
}