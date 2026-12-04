
package com.uniajc.logistics.strategy;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class EstrategiaEnvioTest {

    @Test
    void envioEstandarDebeCostarDiezMil() {
        ServicioEnvio servicio =
                new ServicioEnvio(new EnvioEstandar());

        assertEquals(
                0,
                servicio.calcularCosto(BigDecimal.ZERO)
                        .compareTo(new BigDecimal("10000"))
        );
    }

    @Test
    void envioExpresDebeCostarVeinteMil() {
        ServicioEnvio servicio =
                new ServicioEnvio(
                        new EnvioExpres(
                                new BigDecimal("10000"),
                                new BigDecimal("2000")
                        )
                );

        assertEquals(
                0,
                servicio.calcularCosto(BigDecimal.ZERO)
                        .compareTo(new BigDecimal("20000"))
        );
    }

    @Test
    void envioInternacionalDebeCostarCincuentaMil() {
        ServicioEnvio servicio =
                new ServicioEnvio(new EnvioInternacional());

        assertEquals(
                0,
                servicio.calcularCosto(BigDecimal.ZERO)
                        .compareTo(new BigDecimal("50000"))
        );
    }

    @Test
    void debePermitirCambiarLaEstrategia() {
        ServicioEnvio servicio =
                new ServicioEnvio(new EnvioEstandar());

        servicio.cambiarEstrategia(
                new EnvioExpres(
                        new BigDecimal("10000"),
                        new BigDecimal("2000")
                )
        );

        assertEquals(
                0,
                servicio.calcularCosto(BigDecimal.ZERO)
                        .compareTo(new BigDecimal("20000"))
        );

        assertEquals(
                "Envío exprés",
                servicio.obtenerTipoEnvio()
        );
    }
}
