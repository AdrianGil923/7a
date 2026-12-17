# Code Review Checklist

| Ítem | Estado | Evidencia / pendiente |
|---|---|---|
| Nombres describen variables y unidades | Hecho | `added`, `reused`, `modified`, `hours` |
| Entradas no finitas o incompletas rechazadas | Hecho | Validaciones y parser CSV |
| Tamaños/matrices y grados de libertad verificados | Hecho | n>4 y pivote no nulo |
| Cálculo de regresión aislado de entrada/salida | Hecho | `MultipleRegression` / `Main` |
| Errores comunicados claramente | Hecho | Mensajes de validación |
| Pruebas de referencia y errores | Hecho | 4 pruebas JUnit |
| Revisión impresa, revisor, fecha, hallazgos | Pendiente | Registrar lo ocurrido en la revisión PSP real |
