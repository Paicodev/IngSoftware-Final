# State (Comportamiento)

## Diagrama UML Estándar

```mermaid
classDiagram
    class EstadoDocumento {
        <<interface>>
        +publicar(Documento) void
    }
    class Borrador {
        +publicar(Documento) void
    }
    class Revision {
        +publicar(Documento) void
    }
    class Publicado {
        +publicar(Documento) void
    }
    class Documento {
        -estado: EstadoDocumento
        +setEstado(EstadoDocumento) void
        +publicar() void
    }

    EstadoDocumento <|.. Borrador
    EstadoDocumento <|.. Revision
    EstadoDocumento <|.. Publicado
    Documento o-- "1" EstadoDocumento : delega
```

## Ficha de Defensa

- **Problema que resuelve:** Evita máquinas de estado llenas de `if/switch (estado == ...)` dentro de un objeto cuyo comportamiento cambia drásticamente según su estado interno.
- **Cómo funciona:** `Documento` delega en su `EstadoDocumento` actual pasándose a sí mismo (`this`). Cada estado ejecuta su lógica y decide la transición llamando a `documento.setEstado(...)`.
- **Ventajas:** Elimina condicionales complejos; cada estado encapsula su comportamiento y transiciones.
- **Desventajas:** Excesivo si hay pocos estados simples; los estados concretos suelen acoplarse entre sí al instanciar el estado siguiente.
- **Diferencia con Strategy:** En *Strategy* el cliente elige el algoritmo desde afuera; en *State* los propios estados controlan el cambio de estado interno del contexto.
- **SOLID aplicados:**
  - **SRP:** Cada estado concentra solo la lógica correspondiente a ese estado.
  - **OCP:** Se pueden incorporar nuevos estados sin llenar `Documento` de condicionales.
  - **DIP:** `Documento` delega a través de la abstracción `EstadoDocumento`.
- **Cambio en vivo típico:** *"Agregá un estado `Archivado` o un método `rechazar()`."* → Crear `Archivado implements EstadoDocumento` y actualizar la transición desde `Publicado`.
