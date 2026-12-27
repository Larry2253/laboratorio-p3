# Diseño previo / Disseny previ

| Clase | Responsabilidad | Estado privado | Constructor | Consultas | Cambios | Colabora con |
|---|---|---|---|---|---|---|
| `Participante` | Representar a un participante con un nombre limpio y nunca vacío. | `nombre` (`String`, `final`). Constante: `NOMBRE_POR_DEFECTO = "Participante sin nombre"`. | `Participante(String nombre)`: recorta espacios con `.strip()`; si es `null` o está en blanco (`.isBlank()`), asigna `"Participante sin nombre"`. | `nombre()` | Ninguno (inmutable). | Es utilizada por `Reserva`. |
| `RecursoFormativo` | Controlar la capacidad y las plazas ocupadas de un recurso sin superar el aforo. | `codigo` (`String`, `final`), `nombre` (`String`, `final`), `capacidad` (`int`, `final`), `ocupadas` (`int`). Constantes: `CODIGO_POR_DEFECTO = "SIN-CODIGO"`, `NOMBRE_POR_DEFECTO = "Recurso sin nombre"`, `CAPACIDAD_MINIMA = 1`. | `RecursoFormativo(String codigo, String nombre, int capacidad)`: recorta textos o aplica valor neutro si son `null`/blancos; ajusta cualquier `capacidad < 1` a `1`; inicializa `ocupadas = 0`. | `capacidad()`, `ocupadas()`, `plazasDisponibles()`, `resumen()` | `reservar(int cantidad)`: suma `cantidad` a `ocupadas` solo si `cantidad > 0` y `cantidad <= plazasDisponibles()`; si no, devuelve `false` sin cambiar el estado. | Es utilizada por `Reserva`. |
| `Reserva` | Asociar un participante con un recurso y evitar confirmar dos veces la misma reserva. | `participante` (`Participante`, `final`), `recurso` (`RecursoFormativo`, `final`), `confirmada` (`boolean`). | `Reserva(Participante participante, RecursoFormativo recurso)`: rechaza `null` con `IllegalArgumentException`; inicializa `confirmada = false`. | `estaConfirmada()`, `resumen()` | `confirmar()`: si ya está `confirmada`, devuelve `false`; si no, llama a `recurso.reservar(1)` y solo pasa a `true` si el recurso acepta la plaza. | `Participante`, `RecursoFormativo`. |

**Invariante:**
- En `Participante`: `nombre` nunca es `null`, no está en blanco y no tiene espacios en los extremos.
- En `RecursoFormativo`: `codigo` y `nombre` nunca son `null` ni están en blanco; `capacidad >= 1` y `0 <= ocupadas <= capacidad`.
- En `Reserva`: `participante` y `recurso` nunca son `null`; `confirmada` solo pasa de `false` a `true` una única vez cuando `recurso.reservar(1)` devuelve `true`.

**Predicción de dos escenarios:**
1. **L1 (Normal):** Con un recurso de capacidad `2` y `ocupadas = 0`, confirmar la primera reserva devuelve `true`, deja `ocupadas = 1` y `plazasDisponibles() = 1`.
2. **L5 (Límite constructor):** Crear un recurso con capacidad `0` no lanza excepción; queda con `capacidad = 1`, `ocupadas = 0` y `plazasDisponibles() = 1`.

**Fecha o commit previo:**
27/12/2026