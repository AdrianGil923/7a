# 9. Functional Specification

**Estudiante:** [completar] · **Fecha:** 25/11/2026 · **Programa:** Programa 7 · **#:** 7 · **Instructor:** [completar] · **Lenguaje:** Java

| Clase / función | Declaración / descripción |
|---|---|
| `Main.main(args)` | Lee un archivo con xk en primera línea y pares x|y en las siguientes; presenta el análisis. |
| `ProbeCalculator.analyze(x,y,xk)` | Valida arreglos y calcula correlación, significancia bilateral, regresión y PI de predicción al 70 %. |
| `integrateStudentT(a,b,dof)` | Integra la densidad t mediante Simpson compuesto. |
| `studentTQuantileFromCenterArea(area,dof)` | Busca por bisección el valor t cuya integral desde 0 alcanza el área solicitada. |
| `Analysis` | Resultado inmutable con n, r, r², estadístico t, cola, β0, β1, xk, yk, σ y límites del intervalo. |

Entradas `x`,`y`: mínimo 3 valores numéricos finitos, longitudes iguales y varianza no nula. Las entradas de prueba están en `src/test/resources/com/psp/program7`. El resultado de intervalo no se trunca al dominio de y.
