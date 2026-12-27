# Laboratorio P3 · Biblioteca de recursos

Proyecto Maven en **JDK 26** con tres clases de modelo encapsuladas y un programa cliente que reproduce los seis escenarios de aceptación (`L1`–`L6`).

## Estructura y dependencias
- `es.ies.p3.laboratorio.modelo.Participante`: representa a la persona titular con nombre normalizado (sin dependencias propias).
- `es.ies.p3.laboratorio.modelo.RecursoFormativo`: controla la capacidad mínima (`1`) y las plazas ocupadas (sin dependencias propias).
- `es.ies.p3.laboratorio.modelo.Reserva`: asocia un `Participante` y un `RecursoFormativo` y coordina la confirmación mediante su API pública sin duplicar contadores.
- `es.ies.p3.laboratorio.app.DemoLaboratorio`: punto de entrada que ejecuta los escenarios `L1`–`L6` y la comprobación extra de `reservar()`.

## Compilación y ejecución
Ejecutar **desde la carpeta raíz `laboratorio-p3/`** (donde se encuentra `pom.xml`):

```bash
mvn -q clean compile
java -cp target/classes es.ies.p3.laboratorio.app.DemoLaboratorio
