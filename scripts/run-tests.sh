#!/usr/bin/env sh
set -eu

run_case() {
    label="$1"
    input="$2"
    printf '\n===== %s =====\n' "$label"
    mvn -q -ntp compile exec:java -Dexec.args="$input"
}

run_case "Prueba 1: proxy vs. tamaño real" \
    "src/test/resources/com/psp/program7/prueba-1-tamano.txt"
run_case "Prueba 2: proxy vs. horas reales" \
    "src/test/resources/com/psp/program7/prueba-2-horas.txt"
run_case "Prueba 3: demostración tamaño, programas 3–6" \
    "src/test/resources/com/psp/program7/prueba-3-tamano-demo.txt"
run_case "Prueba 4: demostración horas, programas 3–6" \
    "src/test/resources/com/psp/program7/prueba-4-horas-demo.txt"
