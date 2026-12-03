package com.uniajc.logistics.observer;

import java.time.LocalDateTime;

public record CambioEstadoPedido(
        String estadoAnterior,
        String estadoNuevo,
        LocalDateTime fechaHora
) {
}