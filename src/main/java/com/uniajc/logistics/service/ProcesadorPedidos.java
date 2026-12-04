
package com.uniajc.logistics.service;

import com.uniajc.logistics.chain.ResultadoValidacion;
import com.uniajc.logistics.chain.ValidadorPedido;
import com.uniajc.logistics.command.ComandoPedido;
import com.uniajc.logistics.command.InvocadorPedido;
import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.observer.PedidoObservable;
import com.uniajc.logistics.state.ContextoPedido;
import com.uniajc.logistics.strategy.EstrategiaEnvio;
import com.uniajc.logistics.strategy.ServicioEnvio;

import java.math.BigDecimal;
import java.util.Objects;

public class ProcesadorPedidos {

    private final ValidadorPedido cadenaValidacion;
    private final ContextoPedido contextoPedido;
    private final ServicioEnvio servicioEnvio;
    private final PedidoObservable notificaciones;
    private final InvocadorPedido invocador;

    private Pedido pedidoActual;

    public ProcesadorPedidos(
            ValidadorPedido cadenaValidacion,
            ContextoPedido contextoPedido,
            ServicioEnvio servicioEnvio,
            PedidoObservable notificaciones) {

        this.cadenaValidacion = Objects.requireNonNull(cadenaValidacion);
        this.contextoPedido = Objects.requireNonNull(contextoPedido);
        this.servicioEnvio = Objects.requireNonNull(servicioEnvio);
        this.notificaciones = Objects.requireNonNull(notificaciones);
        this.invocador = new InvocadorPedido();

        this.contextoPedido.establecerNotificaciones(notificaciones);
    }

    public ResultadoValidacion procesar(Pedido pedido) {

        Objects.requireNonNull(pedido, "El pedido es obligatorio");

        ResultadoValidacion resultado =
                cadenaValidacion.validar(pedido);

        if (!resultado.aprobado()) {
            return resultado;
        }

        pedidoActual = pedido;
        contextoPedido.pagar();

        return resultado;
    }

    public Pedido obtenerPedidoActual() {
        return pedidoActual;
    }

    public void prepararPedido() {
        contextoPedido.preparar();
    }

    public void enviarPedido() {
        contextoPedido.enviar();
        invocador.bloquearDeshacer();
    }

    public void entregarPedido() {
        contextoPedido.entregar();
    }

    public void cancelarPedido() {
        contextoPedido.cancelar();
    }

    public void cambiarEstrategiaEnvio(
            EstrategiaEnvio nuevaEstrategia) {

        contextoPedido.validarCambioEstrategiaEnvio();
        servicioEnvio.cambiarEstrategia(nuevaEstrategia);
    }

    public BigDecimal calcularCostoEnvio(
            BigDecimal montoPedido) {

        return servicioEnvio.calcularCosto(montoPedido);
    }

    public void ejecutarComando(ComandoPedido comando) {
        invocador.ejecutarComando(comando);
    }

    public ComandoPedido deshacerUltimoComando() {
        return invocador.deshacerUltimoComando();
    }

    public String obtenerEstado() {
        return contextoPedido.obtenerNombreEstado();
    }

    public String obtenerTipoEnvio() {
        return servicioEnvio.obtenerTipoEnvio();
    }
}
