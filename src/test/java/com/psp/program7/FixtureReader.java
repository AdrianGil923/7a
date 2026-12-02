package com.psp.program7;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

final class FixtureReader {
    private FixtureReader() { }

    static ProbeCalculator.Analysis read(String name) throws IOException {
        InputStream stream=FixtureReader.class.getResourceAsStream(name);
        if(stream==null) throw new IllegalStateException("Falta archivo de datos de prueba: "+name);
        List<String> lines;
        try(BufferedReader reader=new BufferedReader(new InputStreamReader(stream,StandardCharsets.UTF_8))) {
            lines=reader.lines().map(String::trim).filter(s->!s.isEmpty()&&!s.startsWith("#")).toList();
        }
        double estimate=Double.parseDouble(lines.get(0));
        List<Double> xs=new ArrayList<>(),ys=new ArrayList<>();
        for(String line:lines.subList(1,lines.size())) {
            String[] pair=line.split("\\|");
            xs.add(Double.parseDouble(pair[0])); ys.add(Double.parseDouble(pair[1]));
        }
        return new ProbeCalculator().analyze(xs.stream().mapToDouble(Double::doubleValue).toArray(),
                ys.stream().mapToDouble(Double::doubleValue).toArray(),estimate);
    }

    static void assertMatches(ProbeCalculator.Analysis actual,double[] expected) {
        double[] values={actual.correlation(),actual.coefficientOfDetermination(),actual.significanceTailArea(),
                actual.intercept(),actual.slope(),actual.prediction(),actual.predictionRange(),
                actual.upperPredictionInterval(),actual.lowerPredictionInterval()};
        double[] tolerances={1e-8,1e-8,2e-8,1e-7,1e-8,1e-6,1e-6,1e-6,1e-6};
        for(int i=0;i<values.length;i++) assertEquals(expected[i],values[i],tolerances[i],"resultado índice "+i);
    }
}
