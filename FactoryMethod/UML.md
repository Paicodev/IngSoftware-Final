# Factory Method (Creacional)

## Diagrama UML Estándar

```mermaid
classDiagram
    class Transporte {
        <<interface>>
        +entregar() void
    }
    class Camion {
        +entregar() void
    }
    class Barco {
        +entregar() void
    }
    class Logistica {
        <<abstract>>
        +planificarEntrega() void
        #crearTransporte()* Transporte
    }
    class LogisticaTerrestre {
        #crearTransporte() Transporte
    }
    class LogisticaMaritima {
        #crearTransporte() Transporte
    }

    Transporte <|.. Camion
    Transporte <|.. Barco
    Logistica <|-- LogisticaTerrestre
    Logistica <|-- LogisticaMaritima
    Logistica ..> Transporte : «creates»
```

## Ficha de Defensa

- **Problema que resuelve:** Evita acoplar el flujo de negocio (`Logistica`) a clases concretas con `new Camion()` / `new Barco()` dentro de `if/switch`.
- **Cómo funciona:** `Logistica` define la lógica común (`planificarEntrega()`) usando la interfaz `Transporte` y delega la instanciación a las subclases mediante `crearTransporte()`.
- **Ventajas:** Desacopla creación de uso; fácil agregar nuevos transportes sin tocar `Logistica`.
- **Desventajas:** Aumenta la cantidad de clases (una subclase creadora por cada producto nuevo).
- **SOLID aplicados:**
  - **OCP:** Para agregar un nuevo transporte se crean 2 clases nuevas sin modificar `Logistica`.
  - **SRP:** Separa la creación del objeto de la lógica de planificación.
  - **DIP:** `Logistica` depende de la abstracción `Transporte`, no de `Camion` ni `Barco`.
- **Cambio en vivo típico:** *"Agregá transporte aéreo (`Avion`)."* → Crear `Avion implements Transporte` y `LogisticaAerea extends Logistica`.
