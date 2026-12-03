
package com.uniajc.logistics.command;

public class CambiarDireccionCommand implements ComandoPedido {

    private String direccionActual;
    private final String nuevaDireccion;
    private String direccionAnterior;

    public CambiarDireccionCommand(
            String direccionActual,
            String nuevaDireccion) {

        this.direccionActual = direccionActual;
        this.nuevaDireccion = nuevaDireccion;
    }

    @Override
    public void ejecutar() {
        direccionAnterior = direccionActual;
        direccionActual = nuevaDireccion;
    }

    @Override
    public void deshacer() {
        if (direccionAnterior != null) {
            direccionActual = direccionAnterior;
        }
    }

    public String obtenerDireccionActual() {
        return direccionActual;
    }
}
