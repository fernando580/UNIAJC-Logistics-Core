

\# UNIAJC Logistics Core



\## Descripción

UNIAJC Logistics Core es una aplicación de consola desarrollada en Java para gestionar el procesamiento de pedidos de una empresa de logística.



El sistema permite validar pedidos, controlar sus estados, calcular costos de envío, notificar cambios y ejecutar operaciones como aplicar descuentos y cambiar direcciones.



\## Tecnologías utilizadas

\- Java 21

\- Maven

\- JUnit 5

\- Programación orientada a objetos



\## Patrones de diseño implementados



\### 1. Chain of Responsibility

Permite validar los pedidos mediante una cadena de validadores:

\- Validación de stock.

\- Validación de fraude.

\- Validación de cobertura.



\### 2. State

Controla los diferentes estados de un pedido:

\- Pendiente.

\- Pagado.

\- En preparación.

\- Enviado.

\- Entregado.

\- Cancelado.



\### 3. Strategy

Permite seleccionar y cambiar la estrategia de envío:

\- Estándar.

\- Exprés.

\- Internacional.



\### 4. Observer

Permite notificar y registrar los cambios del pedido mediante:

\- ClientNotifier.

\- WarehouseListener.

\- AuditLogger.



\### 5. Command

Permite ejecutar y deshacer operaciones:

\- Aplicar descuentos.

\- Cambiar dirección de entrega.



\## Ejecución del proyecto



Ubicarse en la carpeta principal del proyecto y ejecutar:



```bash

mvn clean test

```



Para ejecutar la aplicación:



```bash

mvn exec:java -Dexec.mainClass="com.uniajc.logistics.App"

```



\## Pruebas



El proyecto cuenta con 21 pruebas automatizadas.



Última ejecución:

\- Pruebas ejecutadas: 21.

\- Errores: 0.

\- Fallos: 0.

\- Resultado: BUILD SUCCESS.



\## Diagramas UML



Los diagramas de clases y de secuencia se encuentran en el archivo:



`DIAGRAMAS\_UML.md`



\## Evidencias



Las capturas de las pruebas y el funcionamiento del sistema se encuentran en la carpeta:



`Evidencias`



\## Autoría



Proyecto académico desarrollado para la asignatura de Ingeniería de Software.

UNIAJC.





