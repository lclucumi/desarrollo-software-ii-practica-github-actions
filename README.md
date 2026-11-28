# Práctica: entregas, pruebas e integración continua

Este proyecto calcula el costo de una entrega y permite practicar pruebas, GitHub Actions y el challenge de integración.

La regla del ejemplo es **2000 por kilómetro**, con un recargo del **25 %** para entregas prioritarias. Por tanto, 5 km cuestan 10000 sin prioridad y 12500 con prioridad.

## Comenzar

Necesitan Java 21, Git e internet para la primera descarga del Gradle Wrapper y las dependencias. En macOS/Linux, desde la raíz del proyecto:

```bash
java -version
chmod +x gradlew
./gradlew clean test
```

En Windows, desde la raíz, ejecuten `gradlew.bat clean test` en lugar de los dos últimos comandos anteriores. El reporte local queda en `build/reports/tests/test/index.html`.

En la versión inicial las pruebas incluidas deben pasar. La clase `DemostracionPruebasFallidasTest` conserva su nombre histórico, pero sus expectativas ya fueron corregidas. El workflow de GitHub Actions **sí está incluido** en [`.github/workflows/ci.yml`](.github/workflows/ci.yml): construye y ejecuta las pruebas y trata de publicar su reporte. Para revisar una ejecución, abran **Actions**, seleccionen el workflow y comprueben el commit, los pasos, el resultado y el artefacto disponible.

## Challenge de clase

Sigan [el challenge: del cambio a la evidencia](CHALLENGE.md). Trabajarán en su propia copia, ejecutarán pruebas, revisarán CI y construirán un componente ejecutable con Docker y señales básicas para investigar fallos. El proyecto inicial **aún no incluye un punto de entrada de aplicación, Dockerfile ni endpoint de salud**: son parte del reto.

El servidor HTTP existente se enlaza a `127.0.0.1` y sus pruebas lo inician de forma local. Para acceder a un servidor desde fuera de un contenedor hay que diseñar la dirección de escucha y el mapeo de puertos; abrir un puerto de Docker por sí solo no modifica la dirección a la que se enlaza el proceso. Mantengan las pruebas existentes y documenten su decisión.
