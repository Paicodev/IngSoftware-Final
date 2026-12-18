# Strategy (Comportamiento)

## Diagrama UML Estándar

```mermaid
classDiagram
    class EstrategiaRuta {
        <<interface>>
        +calcularRuta(String, String) void
    }
    class RutaAuto {
        +calcularRuta(String, String) void
    }
    class RutaPie {
        +calcularRuta(String, String) void
    }
    class NavegadorGPS {
        -estrategia: EstrategiaRuta
        +setEstrategia(EstrategiaRuta) void
        +ir(String, String) void
    }

    EstrategiaRuta <|.. RutaAuto
    EstrategiaRuta <|.. RutaPie
    NavegadorGPS o-- "1" EstrategiaRuta : usa
```

## Ficha de Defensa

- **Problema que resuelve:** Elimina bloques `if/switch` extensos dentro de una clase (`NavegadorGPS`) cuando existen múltiples algoritmos intercambiables para una misma tarea.
- **Cómo funciona:** Encapsula cada algoritmo en una clase que implementa `EstrategiaRuta`; `NavegadorGPS` mantiene una referencia a la interfaz y delega la ejecución.
- **Ventajas:** Permite cambiar algoritmos en tiempo de ejecución; código limpio y testeable por separado.
- **Desventajas:** El cliente debe conocer qué estrategia elegir; puede ser excesivo si hay solo 2 variantes triviales que nunca cambian.
- **SOLID aplicados:**
  - **OCP:** Se agrega una estrategia nueva sin tocar `NavegadorGPS`.
  - **DIP:** `NavegadorGPS` depende de la interfaz `EstrategiaRuta`, no de implementaciones concretas.
  - **LSP:** Cualquier estrategia puede reemplazar a otra sin romper al contexto.
- **Cambio en vivo típico (mencionado por el profe):** *"Agregá ruta en bicicleta."* → Crear `RutaBici implements EstrategiaRuta` (5 líneas) y pasarla a `gps.setEstrategia(new RutaBici())`.
