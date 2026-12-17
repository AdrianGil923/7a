# Functional Specification

1. Leer n registros históricos (LOC agregadas w, reutilizadas x, modificadas y, horas z).
2. Construir ecuaciones normales para `z = β0 + β1·w + β2·x + β3·y`.
3. Resolver los cuatro parámetros con eliminación gaussiana y pivoteo parcial.
4. Calcular la predicción para la terna nueva `(wk,xk,yk)`.
5. Calcular residuos y `σ = sqrt(SSE/(n−4))`.
6. Obtener `t(0.35,n−4)` integrando la densidad t desde cero mediante Simpson y buscando el valor con bisección.
7. Calcular el rango con la fórmula del kit: `t·σ·sqrt(1 + 1/n + (wk−wavg)^2/Sww + (xk−xavg)^2/Sxx + (yk−yavg)^2/Syy)`.
8. Devolver `LPI = predicción − rango` y `UPI = predicción + rango`.

La integral central 0.35 corresponde al intervalo bilateral central del 70%.
