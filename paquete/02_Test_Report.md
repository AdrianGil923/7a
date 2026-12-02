# 2. Test Report — Programa 7

Las pruebas 3 y 4 de esta demostración usan también los datos históricos de la Tabla 1 (programas 3–6 y x₀=95). No son aún las pruebas con datos personales del estudiante; sustituirlos cuando se proporcionen.

| Caso | Descripción / entrada | Resultado | Estado |
|---|---|---|---|
| 1 | Proxy estimado vs. tamaño real añadido/modificado de programas 1–10; x₀=386 | r=.954496574; r²=.911063710; cola=.000017752; a=−22.552532752; b=1.727932426; pred=644.429383764; rango=230.001719702; UPI=874.431103466; LPI=414.427664062 | PASS; referencia PDF coincide |
| 2 | Proxy estimado vs. horas reales de programas 1–10; x₀=386 | r=.933306898; r²=.871061766; cola=.000079820; a=−4.038881575; b=.168126650; pred=60.858005280; rango=27.557647473; UPI=88.415652752; LPI=33.300357807 | PASS; referencia PDF coincide |
| 3 | Programas 3–6, proxy estimado vs. tamaño real; x₀=95 (estimación del programa 7) | r=.718836575; r²=.516726022; cola=.281163425; a=139.919321931; b=.686778663; pred=205.163294930; rango=124.162037710; UPI=329.325332639; LPI=81.001257220 | PASS; sin valor esperado numérico en PDF |
| 4 | Programas 3–6, proxy estimado vs. horas reales; x₀=95 | r=.969111052; r²=.939176231; cola=.030888948; a=−14.877680556; b=.269087956; pred=10.685675278; rango=12.801559357; UPI=23.487234635; LPI=−2.115884080 | PASS; sin valor esperado numérico en PDF |

**Ejecución:** Jenkins corre `mvn -B -ntp verify` en la etapa Test; Maven muestra las cuatro clases y publica el reporte JUnit agregado más JaCoCo. Cada prueba también se puede ejecutar por separado con `mvn -B -ntp -Dtest=<ClaseDePrueba> test`. La salida se compara con Tabla 2 para casos 1–2. El área bilateral integra t con n−2 grados de libertad. El intervalo del caso 4 se deja sin truncar en cero.
