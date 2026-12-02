# 11. Logic Specification

**Estudiante:** [completar] · **Fecha:** 25/11/2026 · **Programa:** Programa 7 · **#:** 7 · **Instructor:** [completar] · **Lenguaje:** Java

## Referencias de diseño

Requisitos y fórmulas del Assignment Kit Program 7; especificaciones operacional, funcional y de estados incluidas en este paquete.

## Pseudocódigo

1. Recibir arreglos x,y y estimación x₀. Rechazar longitudes distintas, menos de tres pares, valores no finitos o variable constante.
2. Calcular promedios x̄,ȳ y sumas centradas Sxx,Syy,Sxy.
3. Calcular r=Sxy/√(Sxx·Syy), r² y t=r√((n−2)/(1−r²)); obtener cola bilateral con t de Student.
4. Calcular b=Sxy/Sxx, a=ȳ−b·x̄ y predicción ŷ=a+b·x₀.
5. Calcular residuos, s=√(SSE/(n−2)), y el cuantil t de probabilidad 0.85 con n−2 grados de libertad.
6. Calcular rango=t·s·√(1+1/n+(x₀−x̄)²/Sxx); devolver ŷ, ŷ+rango y ŷ−rango junto con los demás parámetros.
7. En modo demo, cargar Tabla 1 y ejecutar los cuatro subconjuntos/variables requeridos.
