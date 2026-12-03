
# UNIAJC Logistics Core

## Información del proyecto

- Universidad: Institución Universitaria Antonio José Camacho.
- Programa: Ingeniería de Sistemas.
- Semestre: Sexto.
- Asignatura: Ingeniería de Software II.
- Profesor: Jhon Haide Cano Beltran.

## Integrantes

| Integrante | Rol |
|---|---|
| Leidy Mocayo | Desarrollo de patrones de comportamiento |
| Sebastian Gonzalez | Desarrollo de patrones de comportamiento |
| Jefry Zuñiga | Command, integración, pruebas y documentación |

## Descripción

UNIAJC Logistics Core es un sistema de procesamiento de pedidos
que permite gestionar las operaciones de una plataforma de
comercio electrónico mediante patrones de diseño de
comportamiento.

El sistema aplica principios SOLID, polimorfismo y programación
orientada a objetos para reducir el acoplamiento y evitar
estructuras condicionales dependientes del estado del pedido
o del tipo de envío.

## Patrones implementados

| Patrón | Funcionalidad |
|---|---|
| Chain of Responsibility | Validación de stock, fraude y cobertura logística. |
| State | Gestión del ciclo de vida del pedido. |
| Strategy | Cálculo dinámico de tarifas de envío. |
| Observer | Notificaciones, alistamiento en bodega y auditoría. |
| Command | Descuentos, cambios de dirección y operaciones reversibles. |

## Estados del pedido

Pendiente → Pagado → EnPreparacion → Enviado → Entregado

La cancelación está permitida en los estados Pendiente,
Pagado y EnPreparacion.

Los pedidos enviados no permiten cancelaciones ni
modificaciones administrativas.

## Características

- Validación configurable de pedidos.
- Envíos estándar, express e internacionales.
- Cambio de estrategia antes del pago.
- Notificaciones automáticas al cliente.
- Generación de órdenes de alistamiento.
- Registro de auditoría.
- Aplicación de descuentos.
- Cambio de dirección de entrega.
- Historial de comandos mediante una pila LIFO.
- Operaciones reversibles antes del envío.
- Pruebas automatizadas con JUnit 5.

## Tecnologías utilizadas

- Java 17 o superior.
- Apache Maven.
- JUnit 5.
- Git y GitHub.
- Visual Studio Code.
- PlantUML.

## Estructura del proyecto

    src/
    ├── main/java/com/uniajc/logistics/
    │   ├── app/
    │   ├── command/
    │   ├── exception/
    │   ├── model/
    │   ├── observer/
    │   ├── state/
    │   ├── strategy/
    │   └── validation/
    └── test/java/com/uniajc/logistics/
        ├── command/
        └── integration/

## Instalación

Clonar el repositorio:

    git clone https://github.com/leidyMoncayo/Uniajc-Logistic.git

Ingresar a la carpeta:

    cd Uniajc-Logistic

Compilar el proyecto:

    mvn clean compile

Ejecutar el programa:

    java -cp target/classes com.uniajc.logistics.app.Main

## Pruebas automatizadas

Para ejecutar todas las pruebas:

    mvn clean test

Las pruebas verifican las operaciones reversibles, las
restricciones de estado, el rechazo de pedidos, el cambio
dinámico de estrategias, el principio abierto/cerrado y
la integración de los patrones.

## Diagramas UML

### Diagrama de clases

![Diagrama de clases](docs/clases.png)

[Ver código PlantUML](docs/clases.puml)

### Diagrama de secuencia

![Diagrama de secuencia](docs/secuencia.png)

[Ver código PlantUML](docs/secuencia.puml)

## Principios SOLID

- SRP: cada clase tiene una responsabilidad específica.
- OCP: permite agregar estrategias y validadores sin modificar
  el comportamiento de las clases existentes.
- LSP: las implementaciones respetan sus contratos.
- ISP: se utilizan interfaces con responsabilidades específicas.
- DIP: los módulos dependen de abstracciones.

## Conclusión

La integración de los cinco patrones de comportamiento
permite construir un sistema modular, extensible y mantenible,
facilitando la incorporación de nuevas funcionalidades sin
afectar innecesariamente los componentes existentes.

Proyecto académico de Ingeniería de Software II.
