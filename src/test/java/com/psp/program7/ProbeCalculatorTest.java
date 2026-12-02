package com.psp.program7;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class ProbeCalculatorTest {
    private final ProbeCalculator calculator = new ProbeCalculator();

    @Test void tableTest1Size() throws IOException {
        assertMatches(readFixture("prueba-1-tamano.txt"), new double[]{
                .954496574,.91106371,1.77517e-5,-22.55253275,1.727932426,644.4293838,
                230.0017197,874.4311035,414.427664});
    }
    @Test void tableTest2Hours() throws IOException {
        assertMatches(readFixture("prueba-2-horas.txt"), new double[]{
                .933306898,.871061766,7.98203e-5,-4.038881575,.16812665,60.85800528,
                27.55764748,88.41565276,33.3003578});
    }
    @Test void tableDemoTest3SizePrograms3to6() throws IOException {
        assertMatches(readFixture("prueba-3-tamano-demo.txt"), new double[]{
                .718836575,.516726022,.281163425,139.919321931,.686778663,205.163294930,
                124.162037710,329.325332639,81.001257220});
    }
    @Test void tableDemoTest4HoursPrograms3to6() throws IOException {
        assertMatches(readFixture("prueba-4-horas-demo.txt"), new double[]{
                .969111052,.939176231,.030888948,-14.877680556,.269087956,10.685675278,
                12.801559357,23.487234635,-2.115884080});
    }
    @Test void rejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class,()->calculator.analyze(null,new double[]{1,2,3},1));
        assertThrows(IllegalArgumentException.class,()->calculator.analyze(new double[]{1,2,3},new double[]{1,2},1));
        assertThrows(IllegalArgumentException.class,()->calculator.analyze(new double[]{1,2},new double[]{1,2},1));
        assertThrows(IllegalArgumentException.class,()->calculator.analyze(new double[]{1,Double.NaN,3},new double[]{1,2,3},1));
        assertThrows(IllegalArgumentException.class,()->calculator.analyze(new double[]{1,2,3},new double[]{1,2,3},Double.NaN));
        assertThrows(IllegalArgumentException.class,()->calculator.analyze(new double[]{2,2,2},new double[]{1,2,3},1));
        assertThrows(IllegalArgumentException.class,()->calculator.analyze(new double[]{1,2,3},new double[]{2,2,2},1));
    }
    @Test void handlesPerfectCorrelation() {
        ProbeCalculator.Analysis a=calculator.analyze(new double[]{1,2,3},new double[]{3,5,7},4);
        assertEquals(1,a.correlation(),1e-12); assertEquals(0,a.significanceTailArea(),0);
        assertEquals(9,a.prediction(),1e-12); assertEquals(0,a.predictionRange(),1e-12);
    }

    private ProbeCalculator.Analysis readFixture(String name) throws IOException {
        InputStream stream=getClass().getResourceAsStream(name);
        if(stream==null) throw new IllegalStateException("Falta archivo de datos de prueba: "+name);
        List<String> lines;
        try(BufferedReader reader=new BufferedReader(new InputStreamReader(stream,StandardCharsets.UTF_8))) {
            lines=reader.lines().map(String::trim).filter(s->!s.isEmpty()&&!s.startsWith("#")).toList();
        }
        double estimate=Double.parseDouble(lines.get(0)); List<Double> xs=new ArrayList<>(),ys=new ArrayList<>();
        for(String line:lines.subList(1,lines.size())) { String[] p=line.split("\\|"); xs.add(Double.parseDouble(p[0])); ys.add(Double.parseDouble(p[1])); }
        return calculator.analyze(xs.stream().mapToDouble(Double::doubleValue).toArray(),ys.stream().mapToDouble(Double::doubleValue).toArray(),estimate);
    }

    private static void assertMatches(ProbeCalculator.Analysis a,double[] e) {
        double[] v={a.correlation(),a.coefficientOfDetermination(),a.significanceTailArea(),a.intercept(),a.slope(),a.prediction(),a.predictionRange(),a.upperPredictionInterval(),a.lowerPredictionInterval()};
        double[] tol={1e-8,1e-8,2e-8,1e-7,1e-8,1e-6,1e-6,1e-6,1e-6};
        for(int i=0;i<v.length;i++) assertEquals(e[i],v[i],tol[i],"resultado índice "+i);
    }
}
