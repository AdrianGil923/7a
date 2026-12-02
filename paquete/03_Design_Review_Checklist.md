# 3. PSP2.1 Design Review Checklist

**Producto:** `src/main/java/com/psp/program7/ProbeCalculator.java` · **Revisor / fecha:** [completar con revisión personal]

| Criterio | Estado | Evidencia / observación |
|---|---|---|
| Requisitos cubiertos | Revisado | Correlación, significancia bilateral, regresión y PI 70 % |
| Entradas y límites identificados | Revisado | n≥3; igual longitud; números finitos; variación en x e y |
| Fórmulas y grados de libertad | Revisado | n−2; cuantil 0.85 para intervalo bilateral del 70 % |
| Flujo y estados | Revisado | validar → calcular → presentar; error de validación definido |
| Cálculos estadísticos | Revisado | sxx/syy/sxy; ajuste lineal; residuales; PI de predicción |
| Casos límite / errores | Revisado | correlación perfecta; varianza cero; n insuficiente |
| Trazabilidad a pruebas | Revisado | 4 casos del enunciado, ver Test Report |
| Defectos y correcciones | Pendiente registro real | No se dispone de bitácora observada del estudiante |

Análisis: los resultados de las pruebas 1 y 2 reproducen la tabla esperada del PDF dentro del redondeo mostrado. Revisor, fecha y tiempo de revisión se deben completar con el proceso real de clase.
