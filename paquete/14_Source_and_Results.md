# 14. Código fuente y resultados

El código fuente se entrega en [`ProbeCalculator.java`](../src/main/java/com/psp/program7/ProbeCalculator.java) y [`Main.java`](../src/main/java/com/psp/program7/Main.java), dentro de la estructura Maven. JUnit está en `src/test/java`; los cuatro archivos de entrada están en `src/test/resources`. `pom.xml` configura Java 21, JUnit y JaCoCo. `Jenkinsfile` ejecuta Build/Test/Deliver, publica JUnit y archiva el JAR y el reporte de cobertura. Para verificar localmente: `mvn -B -ntp clean verify`.
