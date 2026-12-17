# State Specification

El programa es sin estado persistente. En cada ejecución CLI:

`Inicio → Validar argumentos → Leer observaciones → Validar n y datos → Construir/resolver matriz → Validar predictoras → Calcular residuales e intervalo → Imprimir resultado → Fin`.

Una entrada inválida transita a `Error` y termina sin resultado numérico. Las ejecuciones no comparten ni modifican datos entre sí.
