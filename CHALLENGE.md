# Challenge · Del cambio a la evidencia

## Propósito

Trabajen con el proyecto de entregas que ya conocen. El reto es seguir una versión desde una regla y sus pruebas hasta una aplicación ejecutable y una comprobación de su estado. Cada decisión debe poder explicarse con resultados observados.

**Alcance:** el repositorio inicial contiene calculador, servicio, servidor HTTP, pruebas y workflow de Actions. El servidor existente se usa desde las pruebas; todavía no hay una aplicación `main`, un Dockerfile ni una ruta `/health`. Esas piezas deben construirse durante el reto. No eliminen ni deshabiliten pruebas para obtener un resultado verde.

## Organización de la sesión · 180 minutos

| Tiempo | Actividad |
| --- | --- |
| 10 min | Leer el reto, organizar equipos e identificar el punto de partida. |
| 25 min | Ejecutar pruebas y analizar casos y resultados. |
| 25 min | Trabajar con Git y revisar Actions y su reporte. |
| 35 min | Preparar una aplicación ejecutable y su imagen Docker. |
| 10 min | Pausa. |
| 35 min | Incorporar y comprobar observabilidad básica. |
| 25 min | Ejecutar pruebas, registrar evidencia y revisar el README. |
| 15 min | Demostrar el resultado y explicar pendientes. |

Pueden consultar el material y los videos de clase. En observabilidad, trabajen con el material publicado esta semana y consulten a la docente si necesitan orientación.

## 1. Trabajen en una copia propia

Cada equipo debe utilizar un **fork** o un repositorio del equipo, no modificar directamente la rama principal de la docente. En GitHub creen su copia y clónenla; sustituyan la URL por la de su copia. En la raíz del proyecto:

```bash
git status
git switch -c challenge/entregas
java -version
```

Registren el commit inicial con `git rev-parse --short HEAD`. En macOS/Linux, si `gradlew` no tiene permiso de ejecución, usen `chmod +x gradlew`. En Windows usen `gradlew.bat` para los comandos Gradle.

## 2. Comprendan y ejecuten las pruebas

La regla es 2000 por kilómetro y 25 % adicional para prioridad. Antes de ejecutar, escriban el resultado esperado para 5 km con y sin prioridad. Revisen las pruebas del calculador, del servicio y del recorrido HTTP.

```bash
./gradlew clean test
```

Esperado para la versión inicial: las pruebas existentes pasan. La clase `DemostracionPruebasFallidasTest` tiene un nombre histórico; sus expectativas actuales ya están corregidas. Abran `build/reports/tests/test/index.html` y registren el resultado. En Windows ejecuten `gradlew.bat clean test`.

Agreguen al menos **una prueba automatizada relevante** de un escenario diferente. Definan la entrada, el resultado esperado y el riesgo que cubre. Ejecuten de nuevo las pruebas. Si una falla, comparen entrada, esperado y observado antes de corregir; no cambien la regla correcta solo para obtener verde.

## 3. Expliquen el workflow y el resultado

Revisen `.github/workflows/ci.yml`: ¿qué eventos lo activan?, ¿qué entorno prepara?, ¿qué comando ejecuta?, ¿en qué condición intenta guardar el reporte? Hagan un commit con sus cambios en la rama del equipo y publiquen esa rama en su propia copia:

```bash
git status
git add .
git commit -m "Agregar prueba para entregas"
git push -u origin challenge/entregas
```

Revisen **Actions** en su repositorio. Identifiquen commit, pasos, resultado y, si se publicó, el artefacto `reporte-pruebas`. Si no aparece, investiguen y documenten la causa; no supongan que existe. El reporte demuestra resultados de pruebas, no es la imagen Docker. El historial y la revisión del equipo deben quedar en su copia, por ejemplo mediante un Pull Request hacia la rama principal de su propio repositorio.

## 4. Hagan ejecutable el servidor y empaquétenlo

Implementen un punto de entrada `main` que construya `DeliveryCostCalculator`, `DeliveryService` y `DeliveryHttpServer`, y que inicie el servidor. Decidan cómo indicar el puerto. Agreguen un `Dockerfile` que compile y pruebe el proyecto con Java 21 y que inicie el componente; no omitan las pruebas para que la imagen se construya.

**Pista importante:** actualmente `DeliveryHttpServer` escucha en `127.0.0.1`. Dentro del contenedor esa dirección es interna al contenedor; un mapeo de puertos por sí solo no hace que el servidor acepte conexiones externas al contenedor. Adapten el diseño de la dirección de escucha para el uso en Docker sin romper las pruebas locales. Justifiquen su elección. No hace falta exponer el servicio a toda la red del computador: pueden publicar solo en `127.0.0.1` del anfitrión.

Desde la carpeta donde crearon el Dockerfile, construyan y ejecuten una imagen. Ejemplo de nombres y puerto; adapten si ya están ocupados:

```bash
docker build -t reto-entregas:1.0 .
docker run -d --name reto-entregas -p 127.0.0.1:8082:8080 reto-entregas:1.0
docker ps --filter name=reto-entregas
curl -i 'http://127.0.0.1:8082/deliveries?transport=bicicleta&km=5&priority=true'
```

**El ejemplo presupone que su aplicación escucha dentro del contenedor en 8080.** Si eligieron otro puerto, ajusten el comando y explíquenlo. Con la regla actual, la solicitud válida debe responder 200 y el texto debe incluir `costo=12500.0`. Expliquen qué representa la imagen, qué representa el contenedor y qué hacen ambos puertos.

## 5. Añadan observabilidad básica

Implementen una ruta `/health` que responda de forma clara cuando el proceso atiende solicitudes. Indiquen explícitamente qué verifica y qué no verifica; una respuesta 200 de esta ruta no demuestra por sí sola que la operación de entregas o una base de datos funcionen.

Registren eventos útiles, por ejemplo inicio del servicio y resultado de una solicitud válida o inválida, con información suficiente para investigar sin escribir contraseñas, tokens ni datos personales innecesarios. Comprueben:

```bash
curl -i http://127.0.0.1:8082/health
curl -i 'http://127.0.0.1:8082/deliveries?transport=bicicleta&km=abc&priority=true'
docker logs reto-entregas
```

La segunda solicitud debe responder 400 con la validación actual para una distancia no numérica. Compárenla con el registro correspondiente. Un 400 por datos inválidos es un rechazo esperado, no una prueba de que el servidor se cayó. Formulen una hipótesis razonable ante un fallo distinto y expliquen cómo la comprobarían.

Añadan una prueba automatizada pertinente para el comportamiento incorporado, por ejemplo la ruta de salud. Ejecuten las pruebas locales y verifiquen otra ejecución de Actions después de publicar el cambio. Identifiquen el commit y el resultado: no basta con decir que «Actions está en verde».

## 6. Evidencias y entrega de la actividad

Preparen una ficha breve:

| Acción o caso | Resultado esperado | Resultado observado | Evidencia y versión | Siguiente paso |
| --- | --- | --- | --- | --- |
| Prueba de una regla | | | | |
| Ejecución de Actions | | | | |
| Solicitud válida | | | | |
| Solicitud inválida y registro | | | | |
| Ruta de salud | | | | |

Incluyan el enlace a su repositorio o Pull Request, el commit y la ruta del reporte o artefacto si existe. Actualicen su README con requisitos, construcción, ejecución, comprobaciones y limitaciones. Cada integrante debe explicar una parte. Si no terminan, señalen qué funciona, qué evidencia tienen y el siguiente paso; no presenten resultados supuestos como observados.

Al terminar, si crearon el contenedor de ejemplo y ya no lo necesitan, deténganlo y elimínenlo:

```bash
docker rm -f reto-entregas
```

Este comando elimina ese contenedor y libera su nombre; no elimina la imagen. Antes de ejecutarlo, verifiquen que se trata del contenedor de esta práctica.

## Para trasladarlo al proyecto del equipo

Identifiquen una regla propia y su prueba, una ejecución de CI, un artefacto identificable, un modo de ejecutar el componente y una señal para investigar fallos. El proyecto final tiene requisitos adicionales, como persistencia y dos reglas de negocio: este challenge ayuda a practicarlos, pero no reemplaza esa entrega.
