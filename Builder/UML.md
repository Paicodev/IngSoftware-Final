# Builder (Creacional)

## Diagrama UML Estándar

```mermaid
classDiagram
    class Computadora {
        -cpu: String
        -ram: int
        -gpu: String
        -ssd: int
        ~Computadora(String, int, String, int)
        +toString() String
    }
    class ComputadoraBuilder {
        -cpu: String
        -ram: int
        -gpu: String
        -ssd: int
        +ComputadoraBuilder(String, int)
        +conGpu(String) ComputadoraBuilder
        +conSsd(int) ComputadoraBuilder
        +build() Computadora
    }

    ComputadoraBuilder ..> Computadora : «creates»
```

## Ficha de Defensa

- **Problema que resuelve:** Evita "constructores telescópicos" gigantes con múltiples parámetros opcionales y `null` difíciles de leer y mantener.
- **Cómo funciona:** `ComputadoraBuilder` recibe los datos obligatorios, ofrece métodos encadenables (`return this`) para los opcionales y `build()` instancia una `Computadora` inmutable.
- **Ventajas:** Código legible y fluido; produce objetos inmutables (`final`); permite valores por defecto claros.
- **Desventajas:** Duplica atributos entre el producto y el builder (más código para objetos simples).
- **SOLID aplicados:**
  - **SRP:** Separa la lógica de construcción paso a paso (`ComputadoraBuilder`) de la representación del objeto (`Computadora`).
  - **OCP:** Se pueden sumar nuevos pasos opcionales o un `Director` de presets sin romper construcciones existentes.
- **Cambio en vivo típico:** *"Agregá refrigeración líquida o un preset de PC gamer."* → Sumar campo `boolean refrigeracionLiquida` + método `conRefrigeracion(boolean)` o una clase `Director`.
