# Test Report — Program 8

| Prueba | Datos / escenario | Resultado esperado del kit | Resultado observado | Estado |
|---|---|---|---|---|
| P1 | Tabla 1; entrada (185,150,45) | β0=.56645, β1=.06533, β2=.008719, β3=.15105; horas 20.76; UPI 26.89; LPI 14.63 | β0=.566457470, β1=.065329255, β2=.008718736, β3=.151048648; horas 20.757369160; UPI 26.888840877; LPI 14.625897442 | Aprobada |
| P2 | Tabla 3; entrada (650,3000,155) | β0=6.7013, β1=.0784, β2=.0150, β3=.2461; horas 140.9; UPI 179.7; LPI 102.1 | β0=6.701336536, β1=.078366037, β2=.015041331, β3=.246056333; horas 140.901985561; UPI 179.751769493; LPI 102.052201630 | Aprobada |
| P3 | Cuatro datos, insuficientes para estimar cuatro parámetros con grados de libertad positivos | Rechazo controlado | `IllegalArgumentException` por n ≤ 4 | Aprobada |
| P4 | Predictoras linealmente dependientes, matriz singular | Rechazo controlado: no hay solución única | `IllegalArgumentException` desde eliminación gaussiana | Aprobada |

Ejecución: `mvn -B -ntp verify`. Resultado: 4 pruebas, 0 fallos, 0 errores. Salida CLI repetible: `paquete/15_Resultados.txt`.
