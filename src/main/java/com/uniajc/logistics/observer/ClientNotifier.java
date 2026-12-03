package com.uniajc.logistics.observer;

public class ClientNotifier implements ObservadorPedido {

    @Override
    public void actualizar(CambioEstadoPedido cambio) {

        System.out.println(
                "Notificación al cliente: El pedido cambió de "
                        + cambio.estadoAnterior()
                        + " a "
                        + cambio.estadoNuevo()
        );
    }
}