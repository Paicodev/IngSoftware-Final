# Prototype (Creacional)

## Diagrama UML Estándar

```mermaid
classDiagram
    class Prototipo~T~ {
        <<interface>>
        +clonar() T
    }
    class Enemigo {
        -tipo: String
        -vida: int
        -x: int
        +Enemigo(String, int, int)
        +Enemigo(Enemigo)
        +setX(int) void
        +clonar() Enemigo
    }
    class RegistroEnemigos {
        -catalogo: Map~String, Enemigo~
        +registrar(String, Enemigo) void
        +obtenerClon(String) Enemigo
    }

    Prototipo <|.. Enemigo
    RegistroEnemigos o-- "*" Enemigo : almacena
```

## Ficha de Defensa

- **Problema que resuelve:** Evita repetir inicializaciones costosas o acoplarse a clases concretas cuando se necesitan copias de un objeto ya configurado.
- **Cómo funciona:** El objeto implementa `clonar()` (usando constructor copia) y `RegistroEnemigos` guarda instancias base en un `Map` para devolver clones independientes.
- **Ventajas:** Reduce costo de inicialización; permite registrar prototipos preconfigurados en tiempo de ejecución.
- **Desventajas:** Si el objeto tiene listas u objetos anidados, hay que cuidar **copia superficial vs. copia profunda** (*shallow vs. deep copy*).
- **SOLID aplicados:**
  - **OCP:** Se pueden registrar nuevos tipos/configuraciones de prototipos sin modificar el registro.
  - **SRP:** Cada prototipo es responsable de saber cómo copiarse a sí mismo.
- **Cambio en vivo típico:** *"Agregá una lista de armas sin compartirla entre clones (deep copy)."* → En `Enemigo(Enemigo otro)` copiar con `new ArrayList<>(otro.armas)`.
