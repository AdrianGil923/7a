package com.psp.program8;

import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;

class Program8Test {
    private final MultipleRegression calculator=new MultipleRegression();
    private static List<MultipleRegression.Observation> data(String file) throws IOException {
        return Files.readAllLines(Path.of("src/test/resources/com/psp/program8/"+file)).stream()
            .filter(line->!line.isBlank()&&!line.startsWith("#"))
            .map(line->line.split(","))
            .map(v->new MultipleRegression.Observation(Double.parseDouble(v[0]),Double.parseDouble(v[1]),Double.parseDouble(v[2]),Double.parseDouble(v[3])))
            .toList();
    }

    @Test void table1MatchesAssignmentExpectedValues() throws IOException {
        var r=calculator.analyze(data("table1.csv"),185,150,45);
        assertEquals(0.56645,r.beta0(),0.00002);assertEquals(0.06533,r.beta1(),0.00002);
        assertEquals(0.008719,r.beta2(),0.000002);assertEquals(0.15105,r.beta3(),0.00002);
        assertEquals(20.76,r.projectedHours(),0.02);assertEquals(26.89,r.upperPredictionInterval(),0.03);
        assertEquals(14.63,r.lowerPredictionInterval(),0.03);
    }
    @Test void table3MatchesAssignmentExpectedValues() throws IOException {
        var r=calculator.analyze(data("table3.csv"),650,3000,155);
        assertEquals(6.7013,r.beta0(),0.002);assertEquals(0.0784,r.beta1(),0.0002);
        assertEquals(0.0150,r.beta2(),0.0002);assertEquals(0.2461,r.beta3(),0.0002);
        assertEquals(140.9,r.projectedHours(),0.2);assertEquals(179.7,r.upperPredictionInterval(),0.3);
        assertEquals(102.1,r.lowerPredictionInterval(),0.3);
    }
    @Test void rejectsTooFewHistoricalObservations() {
        var sample=List.of(new MultipleRegression.Observation(1,1,1,1),new MultipleRegression.Observation(2,2,2,2),new MultipleRegression.Observation(3,3,3,3),new MultipleRegression.Observation(4,4,4,4));
        assertThrows(IllegalArgumentException.class,()->calculator.analyze(sample,1,1,1));
    }
    @Test void rejectsSingularRegressionMatrix() {
        var sample=List.of(new MultipleRegression.Observation(1,1,0,1),new MultipleRegression.Observation(2,2,1,2),new MultipleRegression.Observation(3,3,0,3),new MultipleRegression.Observation(4,4,1,4),new MultipleRegression.Observation(5,5,0,5));
        assertThrows(IllegalArgumentException.class,()->calculator.analyze(sample,1,1,1));
    }
}
