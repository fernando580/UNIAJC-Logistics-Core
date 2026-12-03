
package com.uniajc.logistics;

import com.uniajc.logistics.chain.*;
import com.uniajc.logistics.command.AplicarDescuentoCommand;
import com.uniajc.logistics.command.CambiarDireccionCommand;
import com.uniajc.logistics.command.ComandoPedido;
import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.observer.*;
import com.uniajc.logistics.service.ProcesadorPedidos;
import com.uniajc.logistics.state.ContextoPedido;
import com.uniajc.logistics.strategy.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Configurar la cadena de validacion
        ValidadorPedido cadena = new ValidadorStock(
                Map.of("Laptop", 10)
        );

        cadena.establecerSiguiente(
                new ValidadorFraude(new BigDecimal("500000"))
        ).establecerSiguiente(
                new ValidadorCobertura(
                        Set.of("Cali", "Bogota", "Medellin")
                )
        );

        // 2. Crear el pedido de prueba
        Pedido pedido = new Pedido(
                "PED-001",
                Map.of("Laptop", 2),
                new BigDecimal("250000"),
                false,
                "Cali"
        );

        // 3. Configurar las notificaciones
        PedidoObservable notificaciones = new PedidoObservable();

        notificaciones.agregarObservador(new ClientNotifier());
        notificaciones.agregarObservadorPago(new WarehouseListener());
        notificaciones.agregarObservador(new AuditLogger());
        // 4. Configurar el envio
        ServicioEnvio servicioEnvio =
                new ServicioEnvio(new EnvioEstandar());

        // 5. Crear el procesador principal
        ProcesadorPedidos procesador = new ProcesadorPedidos(
                cadena,
                new ContextoPedido(),
                servicioEnvio,
                notificaciones
        );

        int opcion;

        do {

            System.out.println("\n==================================");
            System.out.println("       UNIAJC LOGISTICS CORE");
            System.out.println("==================================");
            System.out.println("1. Procesar y validar pedido");
            System.out.println("2. Preparar pedido");
            System.out.println("3. Enviar pedido");
            System.out.println("4. Entregar pedido");
            System.out.println("5. Cancelar pedido");
            System.out.println("6. Consultar estado");
            System.out.println("7. Cambiar tipo de envio");
            System.out.println("8. Consultar costo de envio");
            System.out.println("9. Aplicar descuento");
            System.out.println("10. Cambiar direccion");
            System.out.println("11. Deshacer ultimo comando");
            System.out.println("12. Salir");
            System.out.println("==================================");
            System.out.print("Seleccione una opcion: ");

            opcion = leerNumero(scanner);

            try {

                switch (opcion) {

                    // Procesar y validar pedido
                    case 1 -> {

                        ResultadoValidacion resultado =
                                procesador.procesar(pedido);

                        if (resultado.aprobado()) {

                            System.out.println(
                                    "Pedido aprobado y pagado correctamente."
                            );

                        } else {

                            System.out.println(
                                    "Pedido rechazado: "
                                            + resultado.motivo()
                            );
                        }
                    }

                    // Preparar pedido
                    case 2 -> {

                        procesador.prepararPedido();

                        System.out.println(
                                "Pedido preparado correctamente."
                        );
                    }

                    // Enviar pedido
                    case 3 -> {

                        procesador.enviarPedido();

                        System.out.println(
                                "Pedido enviado correctamente."
                        );
                    }

                    // Entregar pedido
                    case 4 -> {

                        procesador.entregarPedido();

                        System.out.println(
                                "Pedido entregado correctamente."
                        );
                    }

                    // Cancelar pedido
                    case 5 -> {

                        procesador.cancelarPedido();

                        System.out.println(
                                "Pedido cancelado."
                        );
                    }

                    // Consultar estado
                    case 6 -> {

                        System.out.println(
                                "Estado actual: "
                                        + procesador.obtenerEstado()
                        );
                    }

                    // Cambiar tipo de envio
                    case 7 -> {

                        System.out.println("\nTIPOS DE ENVIO");
                        System.out.println("1. Estandar");
                        System.out.println("2. Expres");
                        System.out.println("3. Internacional");

                        System.out.print(
                                "Seleccione el envio: "
                        );

                        int tipoEnvio = leerNumero(scanner);

                        Map<Integer, EstrategiaEnvio> estrategias =
                                Map.of(
                                        1, new EnvioEstandar(),
                                        2, new EnvioExpres(),
                                        3, new EnvioInternacional()
                                );

                        EstrategiaEnvio seleccionada =
                                estrategias.get(tipoEnvio);

                        if (seleccionada == null) {

                            System.out.println(
                                    "Opcion de envio no valida."
                            );

                        } else {

                            procesador.cambiarEstrategiaEnvio(
                                    seleccionada
                            );

                            System.out.println(
                                    "Tipo de envio actual: "
                                            + procesador.obtenerTipoEnvio()
                            );
                        }
                    }

                    // Consultar costo de envio
                    case 8 -> {

                        BigDecimal costo =
                                procesador.calcularCostoEnvio(
                                        pedido.montoTotal()
                                );

                        System.out.println(
                                "Tipo de envio: "
                                        + procesador.obtenerTipoEnvio()
                        );

                        System.out.println(
                                "Costo del envio: $" + costo
                        );
                    }

                    // Aplicar descuento (Command)
                    case 9 -> {

                        AplicarDescuentoCommand descuento =
                                new AplicarDescuentoCommand(
                                        pedido.montoTotal(),
                                        new BigDecimal("20000")
                                );

                        procesador.ejecutarComando(descuento);

                        System.out.println(
                                "Descuento aplicado: $20000"
                        );

                        System.out.println(
                                "Nuevo monto: $"
                                        + descuento.obtenerMontoActual()
                        );
                    }

                    // Cambiar direccion (Command)
                    case 10 -> {

                        CambiarDireccionCommand cambioDireccion =
                                new CambiarDireccionCommand(
                                        pedido.destino(),
                                        "Bogota"
                                );

                        procesador.ejecutarComando(cambioDireccion);

                        System.out.println(
                                "Direccion actualizada correctamente."
                        );

                        System.out.println(
                                "Nueva direccion: "
                                        + cambioDireccion.obtenerDireccionActual()
                        );
                    }

                    // Deshacer ultimo comando
                    case 11 -> {

                        ComandoPedido comandoDeshecho =
                                procesador.deshacerUltimoComando();

                        if (comandoDeshecho == null) {

                            System.out.println(
                                    "No hay comandos para deshacer "
                                            + "o la operacion esta bloqueada."
                            );

                        } else if (comandoDeshecho
                                instanceof AplicarDescuentoCommand descuento) {

                            System.out.println(
                                    "Descuento deshecho correctamente."
                            );

                            System.out.println(
                                    "Monto restaurado: $"
                                            + descuento.obtenerMontoActual()
                            );

                        } else if (comandoDeshecho
                                instanceof CambiarDireccionCommand direccion) {

                            System.out.println(
                                    "Cambio de direccion deshecho correctamente."
                            );

                            System.out.println(
                                    "Direccion restaurada: "
                                            + direccion.obtenerDireccionActual()
                            );
                        }
                    }

                    // Salir
                    case 12 -> {

                        System.out.println(
                                "Cerrando UNIAJC Logistics Core..."
                        );
                    }

                    default -> {

                        System.out.println(
                                "Opcion no valida. Intente nuevamente."
                        );
                    }
                }

            } catch (IllegalStateException e) {

                System.out.println(
                        "No se puede realizar la operacion: "
                                + e.getMessage()
                );
            }

        } while (opcion != 12);

        scanner.close();
    }

    // Metodo para leer opciones numericas
    private static int leerNumero(Scanner scanner) {

        try {

            return Integer.parseInt(scanner.nextLine());

        } catch (NumberFormatException e) {

            return -1;
        }
    }
}