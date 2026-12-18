# Patrones de Diseño GoF en Java (9 Patrones)

Repositorio de estudio y práctica para el Final de **Ingeniería de Software**, con **9 patrones GoF** (3 Creacionales, 3 Estructurales y 3 de Comportamiento), sus diagramas UML, fichas de defensa y bloques comentados `// === DEMO EN VIVO ===` listos para descomentar durante la exposición.

## Patrones incluidos

| Categoría | Patrón | Carpeta | Demo en vivo comentada (`// === DEMO EN VIVO ===`) |
| --- | --- | --- | --- |
| **Creacional** | Factory Method | `FactoryMethod/` | Agregar transporte aéreo (`Avion` + `LogisticaAerea`) sin tocar `Logistica` |
| **Creacional** | Builder | `Builder/` | Agregar presets (`DirectorComputadora`) o atributo opcional (`refrigeracionLiquida`) |
| **Creacional** | Prototype | `Prototype/` | Registrar prototipo `dragon` y demostrar copia profunda (*deep copy*) de `armas` |
| **Estructural** | Adapter | `Adapter/` | Agregar un sensor externo en Kelvin (`SensorKelvin` + `SensorKelvinAdapter`) |
| **Estructural** | Decorator | `Decorator/` | Agregar canal de notificación WhatsApp (`ConWhatsApp`) sin tocar los existentes |
| **Estructural** | Proxy | `Proxy/` | Agregar log de auditoría y validación de monto en `TarjetaProxy` sin tocar `CuentaBancaria` |
| **Comportamiento** | Observer | `Observer/` | Suscribir nuevo observador (`RegistroLog`) y alternativa con humedad en `Observador` |
| **Comportamiento** | State | `State/` | Agregar estado `Archivado` y transición desde `Publicado` |
| **Comportamiento** | Strategy | `Strategy/` | Agregar estrategia `RutaBici` sin modificar `NavegadorGPS` |

## Diagramas UML y Fichas de Defensa

- Cada carpeta incluye su propio `UML.md` con diagrama en Mermaid, partes GoF, ventajas/desventajas, principios SOLID aplicados y cambio en vivo típico.
- [`Diagramas_UML_Oficiales.html`](./Diagramas_UML_Oficiales.html) reúne los 9 diagramas UML en formato interactivo offline.

## Cómo compilar y ejecutar un patrón

Desde la carpeta del patrón elegido (por ejemplo, `FactoryMethod/`):

```sh
javac -d bin src/*.java
java -cp bin Main
```

## Cómo usar la Demo en Vivo

En cada patrón, el cambio en vivo típico está incluido y comentado bajo el encabezado `// === DEMO EN VIVO ===` (tanto en las clases nuevas/modificadas como en `src/Main.java`). Para mostrar la extensión en vivo basta con descomentar esos bloques y volver a compilar y ejecutar.
