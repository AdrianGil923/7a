# 10. State Specification

**Estudiante:** [completar] · **Fecha:** 25/11/2026 · **Programa:** Programa 7 · **#:** 7 · **Instructor:** [completar] · **Lenguaje:** Java

| Estado | Descripción | Transición | Condición | Acción |
|---|---|---|---|---|
| Listo | Recibe solicitud o CLI | Validando | Siempre al invocar análisis | Leer x,y,x₀ |
| Validando | Revisa estructura, cantidad, finitud y variación | Calculando | Todas las validaciones pasan | Preparar sumas centradas |
| Validando | Datos inválidos | Error | Falla una regla de entrada | Lanzar IllegalArgumentException |
| Calculando | Calcula estadística y predicción | Presentando | Cálculos completados | Construir Result |
| Presentando | Imprime o devuelve los resultados | Listo | Resultado entregado | Finalizar llamada |
| Error | Error propagado al usuario | Listo | Nueva invocación | Esperar entradas corregidas |
