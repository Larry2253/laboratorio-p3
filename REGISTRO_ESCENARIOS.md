# Escenarios de aceptación (L1–L6)

Ejecución verificada en JDK 26 sobre `es.ies.p3.laboratorio.app.DemoLaboratorio`.

| Caso | Estado previo y datos | Llamada / acción | Predicción (antes de ejecutar) | Salida observada | Explicación |
|---|---|---|---|---|---|
| **L1** (Normal) | `sala` (`R-01`, cap. `2`, ocup. `0`); `r1` de Ada (`pendiente`). | `r1.confirmar()` | `true`; `ocupadas=1`; `disponibles=1`; `r1` pasa a `confirmada`. | `true`; `ocupadas=1`; `disponibles=1`; `Después: Ada \| R-01 \| Sala P3 \| 1 disponibles \| confirmada`. | Comprueba la colaboración normal `Reserva -> RecursoFormativo.reservar(1)`. |
| **L2** (Rechazo) | Estado tras `L1`: `sala` ocup. `1`; `r1` ya `confirmada`. | `r1.confirmar()` | `false`; `ocupadas=1`; `disponibles=1`. | `false`; `ocupadas=1`; `disponibles=1`; `Después: Ada \| R-01 \| Sala P3 \| 1 disponibles \| confirmada`. | La guarda `if (confirmada) return false;` evita volver a llamar a `reservar(1)` y descontar doble plaza. |
| **L3** (Límite) | `sala` ocup. `1` (cap. `2`); `r2` de Linus (`pendiente`). | `r2.confirmar()` | `true`; `ocupadas=2`; `disponibles=0`; `r2` pasa a `confirmada`. | `true`; `ocupadas=2`; `disponibles=0`; `Después: Linus \| R-01 \| Sala P3 \| 0 disponibles \| confirmada`. | Alcanza el límite exacto (`ocupadas == capacidad`) sin superarlo. |
| **L4** (Rechazo) | `sala` llena (`ocupadas=2`, `disponibles=0`); `r3` de Grace (`pendiente`). | `r3.confirmar()` | `false`; `ocupadas=2`; `disponibles=0`; `r3` sigue `pendiente`. | `false`; `ocupadas=2`; `disponibles=0`; `Después: Grace \| R-01 \| Sala P3 \| 0 disponibles \| pendiente`. | `recurso.reservar(1)` devuelve `false` al no quedar plazas y `Reserva` no altera `confirmada`. |
| **L5** (Límite constructor) | Sin objeto previo. | `new RecursoFormativo("R-02", "Sala mínima", 0)` | `capacidad=1`; `ocupadas=0`; `disponibles=1`. | `capacidad=1 \| ocupadas=0 \| disponibles=1`; `Resumen: R-02 \| Sala mínima \| 1 disponibles`. | El constructor protege el invariante ajustando cualquier capacidad `< 1` al mínimo efectivo `1`. |
| **L6** (Normalización) | Sin objetos previos. | `Participante("   Ada Lovelace   ")`, `Participante("   ")`, `Participante(null)`, `RecursoFormativo("  ", "   ", 2)` | `"Ada Lovelace"`, `"Participante sin nombre"`, `"Participante sin nombre"`, `"SIN-CODIGO \| Recurso sin nombre \| 2 disponibles"`. | `[Ada Lovelace]`, `[Participante sin nombre]`, `[Participante sin nombre]`, `SIN-CODIGO \| Recurso sin nombre \| 2 disponibles`. | `.strip()` limpia espacios sobrantes y `null`/blanco adoptan textos neutros documentados. |
| **Extra** (Rechazo `reservar`) | `salaCero` (`capacidad=1`, `ocupadas=0`). | `reservar(0)`, `reservar(-1)`, `reservar(2)` | `false`, `false`, `false`; `ocupadas=0`. | `reservar(0)=false \| reservar(-1)=false \| reservar(2)=false \| ocupadas=0`. | Confirma que cantidades `<= 0` o superiores al hueco libre no cambian `ocupadas`. |


```text
L1: Recurso capacidad 2; confirmar primera reserva
Antes: Ada | R-01 | Sala P3 | 2 disponibles | pendiente
Retorno: true | ocupadas=1 | disponibles=1
Después: Ada | R-01 | Sala P3 | 1 disponibles | confirmada
L2: Confirmar la misma reserva otra vez
Retorno: false | ocupadas=1 | disponibles=1
Después: Ada | R-01 | Sala P3 | 1 disponibles | confirmada
L3: Confirmar segunda reserva sobre el mismo recurso
Retorno: true | ocupadas=2 | disponibles=0
Después: Linus | R-01 | Sala P3 | 0 disponibles | confirmada
L4: Confirmar tercera reserva con recurso lleno
Retorno: false | ocupadas=2 | disponibles=0
Después: Grace | R-01 | Sala P3 | 0 disponibles | pendiente
L5: Crear recurso con capacidad 0
capacidad=1 | ocupadas=0 | disponibles=1
Resumen: R-02 | Sala mínima | 1 disponibles
L6: Nombres con espacios / en blanco
Participante con espacios: [Ada Lovelace]
Participante en blanco:    [Participante sin nombre]
Participante null:         [Participante sin nombre]
Recurso con espacios/vacío: SIN-CODIGO | Recurso sin nombre | 2 disponibles
Extra: cantidades inválidas en reservar()
reservar(0)=false | reservar(-1)=false | reservar(2)=false | ocupadas=0

Process finished with exit code 0