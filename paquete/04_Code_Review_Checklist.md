# 4. Code Review Checklist

**Producto:** `src/main/java/com/psp/program7/ProbeCalculator.java` y `Main.java` · **Revisor / fecha:** [completar con revisión personal]

| Criterio | Estado | Observación |
|---|---|---|
| Entradas validadas antes de operar | Revisado | Longitudes, mínimo de puntos, finitud y varianza |
| Nombres y estructura legibles | Revisado | Funciones separadas por responsabilidad; dataclass de salida |
| Fórmulas implementadas conforme al diseño | Revisado | Fórmulas en `analyze`; CDF t mediante beta incompleta |
| División por cero / casos degenerados | Revisado | x/y constantes rechazadas; r=±1 tratado explícitamente |
| Cálculo numérico | Revisado | Búsqueda binaria del cuantil; límites de iteración |
| Errores comunicados al usuario | Revisado | `IllegalArgumentException` con mensaje descriptivo |
| Resultado y formato | Revisado | Etiquetas; nueve decimales y notación científica para cola |
| Compilación/ejecución | Revisado | Maven `clean verify`; 6 pruebas JUnit completadas |
| Defectos, fase, tiempo y reparación | PENDIENTE | Registrar defectos y tiempos realmente observados |

La lista técnica es una auto revisión asistida de esta versión; no equivale a una revisión independiente firmada. Completar nombre, fecha, tiempo y defectos del proceso real.
