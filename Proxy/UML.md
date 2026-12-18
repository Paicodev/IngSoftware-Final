# Proxy (Estructural)

## Diagrama UML Estándar

```mermaid
classDiagram
    class Pago {
        <<interface>>
        +pagar(double) void
    }
    class CuentaBancaria {
        -saldo: double
        ~CuentaBancaria(double)
        +pagar(double) void
    }
    class TarjetaProxy {
        -cuenta: CuentaBancaria
        -limite: double
        ~TarjetaProxy(CuentaBancaria, double)
        +pagar(double) void
    }

    Pago <|.. CuentaBancaria
    Pago <|.. TarjetaProxy
    TarjetaProxy o-- "1" CuentaBancaria : controla
```

## Ficha de Defensa

- **Problema que resuelve:** Necesitamos controlar el acceso, validar reglas (ej. límite de compra), hacer caché o carga diferida (*Lazy Load*) antes de llegar al objeto real (`CuentaBancaria`), sin modificarlo.
- **Cómo funciona:** `TarjetaProxy` implementa la **misma interfaz** (`Pago`) que `CuentaBancaria`, la envuelve por composición y valida `monto > limite` antes de delegar en `cuenta.pagar(monto)`.
- **Ventajas:** Agrega control/seguridad/logs de forma transparente para el cliente; protege al objeto real.
- **Desventajas:** Suma una capa extra de indirección y puede introducir latencia según el control que realice.
- **SOLID aplicados:**
  - **OCP:** Se agregan validaciones o reglas de acceso sin modificar `CuentaBancaria`.
  - **SRP:** `CuentaBancaria` solo gestiona saldo; `TarjetaProxy` controla reglas de acceso/límite.
  - **LSP / DIP:** El cliente (`Main`) trabaja con `Pago` y puede usar `TarjetaProxy` en lugar de `CuentaBancaria` de forma transparente *(si además tipás el atributo interno como `Pago`, reforzás aún más DIP)*.
- **Cambio en vivo típico:** *"Agregá un log de auditoría o un PIN de seguridad antes de pagar."* → Agregar validación/log dentro de `TarjetaProxy.pagar()` antes de delegar a `cuenta.pagar(monto)`.
