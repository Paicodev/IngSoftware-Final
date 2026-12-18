# Decorator (Estructural)

## Diagrama UML Estándar

```mermaid
classDiagram
    class Notificador {
        <<interface>>
        +enviar(String) void
    }
    class EmailNotificador {
        +enviar(String) void
    }
    class NotificadorDecorator {
        <<abstract>>
        #envuelto: Notificador
        +NotificadorDecorator(Notificador)
        +enviar(String) void
    }
    class ConSMS {
        +ConSMS(Notificador)
        +enviar(String) void
    }
    class ConSlack {
        +ConSlack(Notificador)
        +enviar(String) void
    }

    Notificador <|.. EmailNotificador
    Notificador <|.. NotificadorDecorator
    NotificadorDecorator o-- "1" Notificador : envuelve
    NotificadorDecorator <|-- ConSMS
    NotificadorDecorator <|-- ConSlack
```

## Ficha de Defensa

- **Problema que resuelve:** Evita la explosión de subclases al combinar responsabilidades opcionales (`EmailConSMS`, `EmailConSlack`, `EmailConSMSYSlack`, etc.).
- **Cómo funciona:** `NotificadorDecorator` implementa `Notificador` y guarda otro `Notificador` por composición. Cada decorador concreto llama a `super.enviar()` y agrega su comportamiento.
- **Ventajas:** Permite combinar comportamientos dinámicamente en ejecución; evita herencia múltiple rígida.
- **Desventajas:** Muchas capas encadenadas dificultan el debug; no es trivial quitar un decorador intermedio de la pila.
- **Diferencia con Proxy:** Proxy *controla acceso/validaciones* sobre el objeto real; Decorator *suma responsabilidades apilables* elegidas desde afuera.
- **SOLID aplicados:**
  - **OCP:** Se agregan canales nuevos creando una subclase de `NotificadorDecorator` sin tocar lo existente.
  - **SRP:** Cada canal de envío vive en su propia clase.
  - **DIP:** El decorador depende de la interfaz `Notificador`, no de `EmailNotificador`.
- **Cambio en vivo típico:** *"Agregá WhatsApp."* → Crear `ConWhatsApp extends NotificadorDecorator` (5 líneas).
