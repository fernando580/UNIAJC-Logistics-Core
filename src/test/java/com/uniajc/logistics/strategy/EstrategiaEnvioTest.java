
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
                new BigDecimal("10000"),
                servicio.calcularCosto(BigDecimal.ZERO)
        );
    }

    @Test
    void envioExpresDebeCostarVeinteMil() {
        ServicioEnvio servicio =
                new ServicioEnvio(new EnvioExpres());

        assertEquals(
                new BigDecimal("20000"),
                servicio.calcularCosto(BigDecimal.ZERO)
        );
    }

    @Test
    void envioInternacionalDebeCostarCincuentaMil() {
        ServicioEnvio servicio =
                new ServicioEnvio(new EnvioInternacional());

        assertEquals(
                new BigDecimal("50000"),
                servicio.calcularCosto(BigDecimal.ZERO)
        );
    }

    @Test
    void debePermitirCambiarLaEstrategia() {
        ServicioEnvio servicio =
                new ServicioEnvio(new EnvioEstandar());

        servicio.cambiarEstrategia(new EnvioExpres());

        assertEquals(
                new BigDecimal("20000"),
                servicio.calcularCosto(BigDecimal.ZERO)
        );

        assertEquals("Envío exprés", servicio.obtenerTipoEnvio());
    }
}
