package com.uniajc.logistics.state;

import com.uniajc.logistics.observer.CambioEstadoPedido;
import com.uniajc.logistics.observer.PedidoObservable;

import java.time.LocalDateTime;

public class ContextoPedido {

    private EstadoPedido estado;

    private PedidoObservable notificaciones =
            new PedidoObservable();

    private CambioEstadoPedido ultimoCambioEstado;

    public ContextoPedido() {
        this.estado = new PedidoPendiente();
    }

    public void establecerNotificaciones(
            PedidoObservable notificaciones) {

        if (notificaciones == null) {
            throw new IllegalArgumentException(
                    "El sistema de notificaciones es obligatorio"
            );
        }

        this.notificaciones = notificaciones;
    }

    public void cambiarEstado(EstadoPedido nuevoEstado) {

        String estadoAnterior = estado.obtenerNombre();

        this.estado = nuevoEstado;

        String estadoNuevo = estado.obtenerNombre();

        ultimoCambioEstado = new CambioEstadoPedido(
                estadoAnterior,
                estadoNuevo,
                LocalDateTime.now()
        );

        notificaciones.notificarCambioEstado(
                ultimoCambioEstado
        );
    }

    public EstadoPedido obtenerEstado() {
        return estado;
    }

    public String obtenerNombreEstado() {
        return estado.obtenerNombre();
    }

    public void pagar() {

        estado.pagar(this);

        notificaciones.notificarPedidoPagado(
                ultimoCambioEstado
        );
    }

    public void preparar() {
        estado.preparar(this);
    }

    public void enviar() {
        estado.enviar(this);
    }

    public void entregar() {
        estado.entregar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }
}