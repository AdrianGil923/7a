# Programa 7 — PSP2.1

Proyecto Maven en Java de correlación, significancia de correlación, regresión lineal y el intervalo de predicción bilateral del 70 % descritos en el enunciado.

## Uso

```sh
mvn -B -ntp clean verify
mvn -B -ntp compile exec:java -Dexec.args="src/test/resources/com/psp/program7/prueba-1-tamano.txt"
```

La primera orden ejecuta los cuatro casos JUnit y genera el reporte JaCoCo. Para correr cualquier entrada, el archivo lleva `xk` en la primera línea y después pares `x|y`. La distribución t se integra con Simpson compuesto. En VS Code, abre la carpeta raíz que contiene `pom.xml`.

## Jenkins

El `Jenkinsfile` sigue el patrón Build/Test/Deliver: compila, ejecuta JUnit y publica el reporte, corre los cuatro archivos de demostración y archiva JAR y reporte JaCoCo. El agente Jenkins debe tener JDK 21 y Maven disponibles en `PATH`.

## Archivos

- `src/main/java/com/psp/program7/ProbeCalculator.java`: cálculos estadísticos con integración Simpson.
- `src/main/java/com/psp/program7/Main.java`: interfaz por archivo de entrada.
- `src/test/java/com/psp/program7/ProbeCalculatorTest.java`: seis pruebas automatizadas.
- `src/test/resources/com/psp/program7/`: archivos de datos para los cuatro casos demostrativos.
- `pom.xml`: configuración Maven, Java 21, JUnit, JaCoCo y clase principal del JAR.
- `Jenkinsfile`: pipeline declarativo de compilación, ejecución y archivo del JAR.
- `paquete/`: documentos y hojas del paquete PSP.
- `informe.md`: especificación, fórmulas, reporte de pruebas y resultados.

Los formatos de proceso PSP personales (tiempos observados, defectos, revisiones, instructor y estimaciones personales) requieren los datos reales del estudiante.
