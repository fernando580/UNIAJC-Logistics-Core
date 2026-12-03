
package com.uniajc.logistics.state;

public interface EstadoPedido {

    void pagar(ContextoPedido pedido);

    void preparar(ContextoPedido pedido);

    void enviar(ContextoPedido pedido);

    void entregar(ContextoPedido pedido);

    void cancelar(ContextoPedido pedido);

    String obtenerNombre();
}

