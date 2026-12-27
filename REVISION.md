---

## 2. `REVISION.md`

```markdown
# Revisión y autocontrol

**Fortaleza:**
Los tres objetos mantienen sus atributos privados sin *setters* y `Reserva` no duplica el contador de plazas: delega siempre en `recurso.reservar(1)`.

**Posible estado inválido detectado:**
En el borrador inicial se planteó lanzar `IllegalArgumentException` si `capacidad <= 0` o si un nombre llegaba en blanco o `null`. Además, el constructor de partida de `Reserva` no comprobaba referencias `null`.

**Escenario que falta / conflicto detectado:**
Al contrastar ese borrador con los escenarios oficiales `L5` y `L6`, lanzar excepciones rompía ambos casos (exigen capacidad efectiva `1` y texto neutro documentado). También faltaba comprobar directamente `reservar(0)`, `reservar(-1)` y `reservar(2)` en `DemoLaboratorio`.

**Pregunta de comprensión:**
¿Qué ocurriría si `Reserva.confirmar()` cambiara `this.confirmada = true` *antes* de llamar a `recurso.reservar(1)`?
Que en `L4` (recurso lleno), la reserva quedaría falsamente como `confirmada` aunque no hubiera conseguido plaza.

**Respuesta: acepto, adapto o rechazo y por qué:**
Adapto la política de los constructores de `Participante` y `RecursoFormativo` para cumplir `L5` (`capacidad < 1 -> 1`) y `L6` (`.strip()` + texto neutro), mantengo el rechazo de `null` con `IllegalArgumentException` en `Reserva` (no puede existir una reserva sin participante o sin recurso) y añado la comprobación extra de cantidades inválidas en `reservar()` dentro de `DemoLaboratorio`.

**Ejecución posterior:**
Ejecutado `es.ies.p3.laboratorio.app.DemoLaboratorio` con JDK 26 en IntelliJ (`Process finished with exit code 0`). Comprobado `L5` (`capacidad=1 | ocupadas=0 | disponibles=1`), `L6` (`[Ada Lovelace]`, `[Participante sin nombre]`, `SIN-CODIGO | Recurso sin nombre | 2 disponibles`) y el caso extra (`reservar(0)=false | reservar(-1)=false | reservar(2)=false | ocupadas=0`).