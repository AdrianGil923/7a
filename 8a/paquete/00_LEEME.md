# Paquete de entrega — PSP2.1 Program 8

Proyecto Java 21 con Maven, JUnit 5, JaCoCo y pipeline Jenkins de tres etapas (Build, Test, Deliver). El proyecto contiene el algoritmo, sus pruebas, los datos de prueba publicados por el kit CMU y esta documentación PSP.

## Estado de la entrega

- Implementación ejecutable y cuatro pruebas automatizadas: completado.
- Resultados reproducen las Tablas 2 y 4 del Assignment Kit: completado.
- Formularios técnicos (requisitos, diseño, revisiones): preparados para revisión.
- Datos de proceso personales (identidad, plan PROBE, tamaños LOC propios, horas, defectos, PIP basado en experiencia): requieren los registros reales de Adrian. No se inventaron.

## Orden de entrega solicitado por el Assignment Kit

1. `01_Project_Plan_Summary.md`
2. `02_Test_Report.md`
3. `03_Design_Review_Checklist.md`
4. `04_Code_Review_Checklist.md`
5. `05_PIP.md`
6. `06_Size_Estimating.md`
7. `07_PROBE_Calculation.md`
8. `08_Operational_Specification.md`
9. `09_Functional_Specification.md`
10. `10_State_Specification.md`
11. `11_Logic_Specification.md`
12. `12_Time_Recording.csv`
13. `13_Defect_Recording.csv`
14. Código fuente (`src/main/java`)
15. Resultados (`15_Resultados.txt`) y reporte JUnit (`target/surefire-reports`)

## Ejecutar

```bash
mvn -B -ntp verify
./scripts/run-tests.sh
```

Para una entrada propia, prepara un CSV con una fila por programa histórico, columnas `w,x,y,z` (LOC agregadas, LOC reutilizadas, LOC modificadas, horas), y ejecuta:

```bash
mvn -q compile exec:java -Dexec.args="ruta/historicos.csv LOC_agregadas LOC_reutilizadas LOC_modificadas"
```

Para Jenkins, crea un Pipeline que apunte al repositorio Git de este proyecto y use el `Jenkinsfile` incluido. El pipeline reporta JUnit y archiva el JAR, JaCoCo y el paquete PSP.
