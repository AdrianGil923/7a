# Informe — Programa 7 PSP2.1

**Lenguaje:** Java con Maven · **Fuentes:** [`ProbeCalculator.java`](src/main/java/com/psp/program7/ProbeCalculator.java), [`Main.java`](src/main/java/com/psp/program7/Main.java) · **Estudiante/instructor:** completar con datos reales.

## Fórmulas en palabras sencillas

- `Sxx` y `Syy` miden cuánto se dispersan x e y alrededor de sus promedios; `Sxy` mide si suelen variar en el mismo sentido. `r=Sxy/√(Sxx·Syy)` expresa la fuerza y dirección de esa relación, y `r²` es la proporción de variación asociada al ajuste lineal.
- Para significancia, `t=|r|√((n−2)/(1−r²))`. El programa integra con Simpson la densidad t desde 0 hasta `t`, usando `n−2` grados de libertad. Si esa integral es `p`, el área bilateral de cola es `1−2p`: cuanto menor, menos compatible es la correlación observada con una relación casual bajo correlación cero.
- La recta ajustada es `y=β0+β1x`, con `β1=Sxy/Sxx` y `β0=ȳ−β1x̄`. Para `xk`, la predicción es `yk=β0+β1xk`.
- `σ=√(SSE/(n−2))` resume el error residual. El rango usa el cuantil t que deja 0.35 de área entre 0 y t (equivalente al intervalo bilateral central del 70 %) multiplicado por `σ` y por el factor que considera cantidad y posición de los datos. Los límites son `yk±Range`.

El método de Simpson compuesto aproxima el área bajo la curva dividiendo el intervalo en un número par de segmentos y ponderando los extremos, puntos alternos y puntos pares. Para encontrar el cuantil, el programa busca el valor cuyo integral de 0 a t sea 0.35.

## Uso y validación

Desde la carpeta raíz puedes ejecutar todas las pruebas con `mvn -B -ntp clean verify`, o cada una por separado con `mvn -B -ntp -Dtest=Prueba1TamanoTest test` (cambia la clase para las pruebas 2–4). Jenkins conserva las etapas Build/Test/Deliver y Maven lista las cuatro clases durante Test. Para ejecutar un archivo de cálculo, usa `mvn -B -ntp compile exec:java -Dexec.args="ruta/al/archivo.txt"`. `analyze` valida pares, longitudes, finitud y variación antes de calcular.

## Resultados verificados

La ejecución Java reproduce los valores publicados para las pruebas 1 y 2 dentro del redondeo indicado. Los resultados numéricos de las demostraciones 3–4 están en [`paquete/15_Resultados.txt`](paquete/15_Resultados.txt). Esas dos demostraciones usan los valores de la Tabla 1 (programas 3–6, `xk=95`), y no sustituyen tus pruebas personales.

Con el criterio indicado en la tarea, el caso 3 de demostración tiene cola `0.281163425` (≥0.2, probablemente casual); el caso 4 tiene `0.030888948` (≤0.05, correlación fuerte). Este umbral es la regla de interpretación del ejercicio.

## Datos personales necesarios para cerrar el paquete

Nombre e instructor; tus proxies estimados, tamaños reales y horas de programas 3–6 y el proxy `xk` del programa 7; datos históricos PSP requeridos por tu plantilla PROBE; tiempos reales por fase; defectos que realmente encontraste; conteo de tamaño según el estándar del curso; y fechas/nombres de revisiones. Sin esos datos, las hojas correspondientes permanecen pendientes.
