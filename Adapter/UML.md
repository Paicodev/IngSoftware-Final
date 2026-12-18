# Adapter (Estructural)

## Diagrama UML Estándar

```mermaid
classDiagram
    class Termometro {
        <<interface>>
        +obtenerCelsius() double
    }
    class SensorFahrenheit {
        +leerFahrenheit() double
    }
    class SensorAdapter {
        -sensor: SensorFahrenheit
        +SensorAdapter(SensorFahrenheit)
        +obtenerCelsius() double
    }

    Termometro <|.. SensorAdapter
    SensorAdapter o-- "1" SensorFahrenheit : adapta
```

## Ficha de Defensa

- **Partes oficiales (GoF):** **Objetivo / Target** (`Termometro`) · **Adaptado / Adaptee** (`SensorFahrenheit`) · **Adaptador / Adapter** (`SensorAdapter`).
- **Problema que resuelve:** Tu sistema trabaja con la interfaz `Termometro` (`obtenerCelsius()`), pero un sensor externo cerrado (`SensorFahrenheit`) no implementa esa interfaz y devuelve grados Fahrenheit (`leerFahrenheit()`).
- **Cómo funciona:** `SensorAdapter` implementa `Termometro`, envuelve a `SensorFahrenheit` por composición y dentro de `obtenerCelsius()` llama a `leerFahrenheit()` y convierte `(f - 32) * 5 / 9`.
- **Ventajas:** Reutiliza librerías externas o código legado sin modificarlos; desacopla el cliente del proveedor externo.
- **Desventajas:** Suma clases intermedias de traducción; si controlás el código fuente de la clase externa, a veces conviene modificarla directo.
- **SOLID aplicados:**
  - **SRP:** Separa la traducción de interfaz y unidades de la lógica del sistema.
  - **OCP:** Podés sumar adaptadores para otros sensores (ej. `SensorKelvinAdapter`) sin tocar el cliente.
  - **DIP:** El cliente (`Main`) depende de la interfaz `Termometro`, no de `SensorFahrenheit`.
- **Cambio en vivo típico:** *"Agregá un sensor en Kelvin (`SensorKelvin`)."* → Crear `SensorKelvinAdapter implements Termometro` que devuelva `sensor.leerKelvin() - 273.15`.
