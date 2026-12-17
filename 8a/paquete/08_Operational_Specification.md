# Operational Specification

- **Propósito:** estimar horas de desarrollo desde LOC agregadas, reutilizadas y modificadas, con intervalo de predicción al 70%.
- **Plataforma:** Java 21; invocación por CLI mediante Maven; Jenkins puede compilar, probar y publicar reportes.
- **Entrada histórica:** archivo UTF-8, una observación por línea, cuatro campos numéricos `w,x,y,z` separados por coma, punto y coma o espacios; `#` inicia comentario.
- **Entrada del pronóstico:** ruta del CSV y tres cantidades LOC finitas, no negativas si así lo exige el estándar adoptado por el estudiante.
- **Salida:** β0…β3, horas proyectadas, σ residual, t(0.35,n−4), rango, LPI y UPI.
- **Restricciones:** n>4; las tres variables predictoras deben variar; matriz de ecuaciones normales no singular.
- **Errores:** argumentos incorrectos, archivo no legible, campo inválido o sistema singular producen mensaje/excepción; no se informa una predicción falsa.
