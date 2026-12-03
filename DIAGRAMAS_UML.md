
# DIAGRAMAS UML
## Proyecto: UNIAJC Logistics Core

## 1. Diagrama de clases

```mermaid
classDiagram
    class Pedido {
        +String id
        +Map productos
        +BigDecimal montoTotal
        +boolean clienteConHistorial
        +String destino
    }

    class ContextoPedido {
        -EstadoPedido estadoActual
        +pagar()
        +preparar()
        +enviar()
        +entregar()
        +cancelar()
        +cambiarEstado()
    }

    class EstadoPedido {
        <<interface>>
        +pagar()
        +preparar()
        +enviar()
        +entregar()
        +cancelar()
    }

    class PedidoPendiente
    class PedidoPagado
    class PedidoEnPreparacion
    class PedidoEnviado
    class PedidoEntregado
    class PedidoCancelado

    class EstrategiaEnvio {
        <<interface>>
        +calcularCosto()
        +obtenerNombre()
    }

    class EnvioEstandar
    class EnvioExpres
    class EnvioInternacional
    class ServicioEnvio {
        +cambiarEstrategia()
        +calcularCosto()
    }

    class ValidadorPedido {
        <<abstract>>
        +validar()
        +establecerSiguiente()
    }

    class ValidadorStock
    class ValidadorFraude
    class ValidadorCobertura

    class ObservadorPedido {
        <<interface>>
        +actualizar()
    }

    class ClientNotifier
    class AuditLogger
    class WarehouseListener

    class ComandoPedido {
        <<interface>>
        +ejecutar()
        +deshacer()
    }

    class AplicarDescuentoCommand
    class CambiarDireccionCommand
    class InvocadorPedido {
        +ejecutarComando()
        +deshacerUltimoComando()
    }

    Pedido --> ContextoPedido
    ContextoPedido --> EstadoPedido
    EstadoPedido <|.. PedidoPendiente
    EstadoPedido <|.. PedidoPagado
    EstadoPedido <|.. PedidoEnPreparacion
    EstadoPedido <|.. PedidoEnviado
    EstadoPedido <|.. PedidoEntregado
    EstadoPedido <|.. PedidoCancelado

    ServicioEnvio --> EstrategiaEnvio
    EstrategiaEnvio <|.. EnvioEstandar
    EstrategiaEnvio <|.. EnvioExpres
    EstrategiaEnvio <|.. EnvioInternacional

    ValidadorPedido <|-- ValidadorStock
    ValidadorPedido <|-- ValidadorFraude
    ValidadorPedido <|-- ValidadorCobertura

    ObservadorPedido <|.. ClientNotifier
    ObservadorPedido <|.. AuditLogger

    ComandoPedido <|.. AplicarDescuentoCommand
    ComandoPedido <|.. CambiarDireccionCommand
    InvocadorPedido --> ComandoPedido
```

## 2. Diagrama de secuencia: procesamiento de un pedido

```mermaid
sequenceDiagram
    actor Usuario
    participant App
    participant Procesador as ProcesadorPedidos
    participant Validador as Cadena de validacion
    participant Contexto as ContextoPedido
    participant Estado as EstadoPedido
    participant Cliente as ClientNotifier
    participant Bodega as WarehouseListener
    participant Auditoria as AuditLogger

    Usuario->>App: Selecciona procesar pedido
    App->>Procesador: procesarPedido()
    Procesador->>Validador: validar pedido
    Validador-->>Procesador: resultado de validacion

    alt Pedido aprobado
        Procesador->>Contexto: pagar()
        Contexto->>Estado: pagar()
        Estado-->>Contexto: cambio de estado a Pagado
        Contexto->>Cliente: notificar cambio
        Contexto->>Bodega: notificar pago
        Contexto->>Auditoria: registrar cambio
        Contexto-->>App: pago exitoso
        App-->>Usuario: mostrar confirmacion
    else Pedido rechazado
        Procesador-->>App: motivo del rechazo
        App-->>Usuario: mostrar error
    end
```

## 3. Patrones implementados

- **Chain of Responsibility:** valida el pedido mediante stock, fraude y cobertura.
- **State:** controla las transiciones del pedido.
- **Strategy:** permite cambiar la estrategia de envío.
- **Observer:** notifica los cambios de estado y registra eventos.
- **Command:** permite aplicar descuentos, cambiar direcciones y deshacer operaciones.



