# Uso o no uso de IA

**Propósito:**
Contrastar el diseño de las tres clases de `laboratorio-p3`, revisar encapsulación frente a la rúbrica pública y comprobar que las políticas de constructores encajaran con los escenarios `L1`–`L6`.

**Diseño humano previo: fecha o commit:**
27/12/2026 — `FICHA_NO_UML.md` completado antes de cerrar el código final.

**Propuesta recibida o material de contraste:**
Gemini propuso inicialmente lanzar `IllegalArgumentException` ante `capacidad <= 0` y ante nombres en blanco o `null`, y sugirió un método auxiliar con `Runnable` y lambdas para probar constructores en `DemoLaboratorio`.

**Aceptado y motivo:**
- Estructura de atributos `private final` sin *setters* y guarda `if (confirmada) return false;` antes de llamar a `recurso.reservar(1)`.
- Comprobación de `null` en el constructor de `Reserva` para evitar `NullPointerException` en `resumen()` y `confirmar()`.
- Uso de `.strip()` e `.isBlank()` para `L6` y consultas de solo lectura (`capacidad()`, `ocupadas()`, `estaConfirmada()`).

**Rechazado y motivo:**
- Rechazado lanzar excepción cuando `capacidad <= 0` o cuando los nombres están vacíos/en blanco, porque contradice `L5` (capacidad efectiva `1`) y `L6` (texto neutro documentado).
- Rechazado el auxiliar con `Runnable` y lambdas en `DemoLaboratorio` por añadir complejidad innecesaria respecto al nivel trabajado en P3.

**Comandos, escenarios y salida:**
Ejecución verificada en JDK 26 (`es.ies.p3.laboratorio.app.DemoLaboratorio`) cubriendo `L1`–`L6` y el caso extra de `reservar()`, con `Process finished with exit code 0` y sin discrepancias frente a la predicción (salida íntegra sin rutas locales en `REGISTRO_ESCENARIOS.md`).

**Cambio y defensa sin IA:**
Puedo explicar por qué `r1`, `r2` y `r3` comparten la misma referencia `sala` (las tres ven cambiar `ocupadas`), por qué los atributos son `private` sin *setters*, qué regla protege `confirmar()` y `reservar()`, y cómo añadir una cancelación (`liberar(int)` + `cancelar()`) si se pide en la defensa.
