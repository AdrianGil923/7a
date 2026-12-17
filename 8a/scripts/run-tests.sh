#!/usr/bin/env sh
set -eu
run_case() {
  label="$1"; file="$2"; added="$3"; reused="$4"; modified="$5"
  printf '\n===== %s =====\n' "$label"
  mvn -q -ntp compile exec:java -Dexec.args="$file $added $reused $modified"
}
run_case "Prueba 1: históricos Tabla 1" "src/test/resources/com/psp/program8/table1.csv" 185 150 45
run_case "Prueba 2: históricos Tabla 3" "src/test/resources/com/psp/program8/table3.csv" 650 3000 155
