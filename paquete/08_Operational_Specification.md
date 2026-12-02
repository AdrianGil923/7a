# 8. Operational Specification

**Estudiante:** [completar] · **Programa:** Programa 7 · **Programa #:** 7 · **Instructor:** [completar] · **Lenguaje:** Java

| Escenario | Objetivo del usuario | Pasos / fuente | Acción y respuesta |
|---|---|---|---|
| 1 | Ejecutar cálculos pedidos | Usuario: `mvn -B -ntp compile exec:java -Dexec.args="archivo.txt"` | Lee xk y los pares x|y del archivo e imprime parámetros calculados. |
| 2 | Revisar casos demostrativos | Ejecutar los archivos `prueba-1` a `prueba-4-demo` mediante el pipeline Jenkins | Devuelve en consola métricas de regresión y PI para cuatro casos. |
| 3 | Corregir datos inaceptables | El analizador recibe datos inválidos | Lanza `IllegalArgumentException` con la condición que debe corregirse. |
