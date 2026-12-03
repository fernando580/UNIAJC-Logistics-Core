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

public class ProcesadorPedidos {

    private final ValidadorPedido cadenaValidacion;
    private final ContextoPedido contextoPedido;
    private final ServicioEnvio servicioEnvio;
    private final PedidoObservable notificaciones;
    private final InvocadorPedido invocador;

    public ProcesadorPedidos(
            ValidadorPedido cadenaValidacion,
            ContextoPedido contextoPedido,
            ServicioEnvio servicioEnvio,
            PedidoObservable notificaciones) {

        this.cadenaValidacion = cadenaValidacion;
        this.contextoPedido = contextoPedido;
        this.servicioEnvio = servicioEnvio;
        this.notificaciones = notificaciones;
        this.invocador = new InvocadorPedido();

        this.contextoPedido.establecerNotificaciones(
                notificaciones
        );
    }

    public ResultadoValidacion procesar(Pedido pedido) {

        ResultadoValidacion resultado =
                cadenaValidacion.validar(pedido);

        if (!resultado.aprobado()) {
            return resultado;
        }

        contextoPedido.pagar();

        return resultado;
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

        if (!"Pendiente".equals(
                contextoPedido.obtenerNombreEstado())) {

            throw new IllegalStateException(
                    "El tipo de envio solo se puede cambiar antes del pago"
            );
        }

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