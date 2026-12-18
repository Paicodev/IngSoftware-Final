# Observer (Comportamiento)

## Diagrama UML Estándar

```mermaid
classDiagram
    class Observador {
        <<interface>>
        +actualizar(double) void
    }
    class PantallaTV {
        +actualizar(double) void
    }
    class AlertaCelular {
        +actualizar(double) void
    }
    class EstacionClima {
        -observadores: List~Observador~
        -temperatura: double
        +suscribir(Observador) void
        +desuscribir(Observador) void
        +setTemperatura(double) void
        -notificar() void
    }

    Observador <|.. PantallaTV
    Observador <|.. AlertaCelular
    EstacionClima o-- "*" Observador : notifica
```

## Ficha de Defensa

- **Problema que resuelve:** Permite que múltiples objetos se enteren automáticamente de cambios en el estado de otro sin acoplarlos fuerte ni hacer consultas repetitivas (*polling*).
- **Cómo funciona:** Relación 1 a muchos: `EstacionClima` guarda una `List<Observador>` y recorre la lista llamando a `actualizar()` cada vez que cambia `temperatura`.
- **Ventajas:** Bajo acoplamiento entre emisor y suscriptores; suscripción/desuscripción dinámica en ejecución.
- **Desventajas:** El orden de notificación no está garantizado; olvidar desuscribir observadores puede generar fugas de memoria (*memory leaks*).
- **SOLID aplicados:**
  - **OCP:** Se agregan nuevos observadores sin modificar `EstacionClima`.
  - **DIP:** `EstacionClima` depende de la interfaz `Observador`, no de `PantallaTV` ni `AlertaCelular`.
  - **ISP:** Interfaz chica con un único método `actualizar()`.
- **Cambio en vivo típico (mencionado por el profe):** *"Agregá un observador (`RegistroLog`) o hacé que también observe humedad."* → Crear clase `implements Observador`, o pasar `double humedad` en `actualizar(temp, humedad)`.
