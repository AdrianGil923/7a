# Design Review Checklist

| Revisión | Estado | Nota |
|---|---|---|
| Requisitos de entrada y salida definidos | Hecho | Ver especificación funcional |
| Validar cantidad de observaciones (n > 4) | Hecho | Se necesitan grados de libertad positivos |
| Resolver β0…β3 por ecuaciones normales | Hecho | Eliminación gaussiana con pivoteo parcial |
| Calcular residuales y σ con divisor n−4 | Hecho | Fórmula del Assignment Kit |
| Calcular t(0.35,n−4) numéricamente | Hecho | Simpson + búsqueda binaria |
| Calcular UPI/LPI simétricos alrededor de la estimación | Hecho | Fórmula del kit |
| Tratar matriz singular y predictor sin variación | Hecho | Rechazo explícito |
| Confirmar revisión presencial/impresa según curso | Pendiente | Debe realizarla y fecharla el estudiante |
| Revisor / fecha / defectos encontrados | Pendiente | Completar con revisión real; no se asumió revisión humana |
