package com.uniajc.logistics.observer;

public class WarehouseListener implements ObservadorPago {

    @Override
    public void pedidoPagado(CambioEstadoPedido cambio) {

        System.out.println(
                "Aviso al almacén: El pedido fue pagado. "
                        + "Se puede generar la orden de alistamiento."
        );
    }
}