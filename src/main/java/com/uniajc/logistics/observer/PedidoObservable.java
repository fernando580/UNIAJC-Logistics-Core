package com.uniajc.logistics.observer;

import java.util.ArrayList;
import java.util.List;

public class PedidoObservable {

    private final List<ObservadorPedido> observadores =
            new ArrayList<>();

    private final List<ObservadorPago> observadoresPago =
            new ArrayList<>();

    public void agregarObservador(ObservadorPedido observador) {
        observadores.add(observador);
    }

    public void agregarObservadorPago(ObservadorPago observador) {
        observadoresPago.add(observador);
    }

    public void notificarCambioEstado(CambioEstadoPedido cambio) {

        for (ObservadorPedido observador : observadores) {
            observador.actualizar(cambio);
        }
    }

    public void notificarPedidoPagado(CambioEstadoPedido cambio) {

        for (ObservadorPago observador : observadoresPago) {
            observador.pedidoPagado(cambio);
        }
    }
}