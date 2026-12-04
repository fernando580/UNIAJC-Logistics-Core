
package com.uniajc.logistics.state;

public interface EstadoPedido {

    void pagar(ContextoPedido pedido);

    void preparar(ContextoPedido pedido);

    void enviar(ContextoPedido pedido);

    void entregar(ContextoPedido pedido);

    void cancelar(ContextoPedido pedido);

    String obtenerNombre();

    default void validarCambioEstrategiaEnvio() {
        throw new IllegalStateException(
                "El tipo de envio solo se puede cambiar antes del pago"
        );
    }
}
