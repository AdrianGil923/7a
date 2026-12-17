package com.psp.program8;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** CLI: <archivo-historico.csv> <LOC-agregadas> <LOC-reutilizadas> <LOC-modificadas>. */
public final class Main {
    private Main() { }
    public static void main(String[] args) throws IOException {
        if(args.length!=4) {
            System.err.println("Uso: mvn -q exec:java -Dexec.args=\"<csv> <agregadas> <reutilizadas> <modificadas>\"");
            System.exit(2);
        }
        List<MultipleRegression.Observation> observations=new ArrayList<>();
        for(String line:Files.readAllLines(Path.of(args[0]))) {
            String clean=line.strip();if(clean.isEmpty()||clean.startsWith("#"))continue;
            String[] fields=clean.split("[,;\\s]+");
            if(fields.length!=4)throw new IllegalArgumentException("Cada fila del CSV debe tener cuatro columnas: w,x,y,z: "+line);
            observations.add(new MultipleRegression.Observation(Double.parseDouble(fields[0]),Double.parseDouble(fields[1]),Double.parseDouble(fields[2]),Double.parseDouble(fields[3])));
        }
        var result=new MultipleRegression().analyze(observations,Double.parseDouble(args[1]),Double.parseDouble(args[2]),Double.parseDouble(args[3]));
        System.out.println("Resultado de regresión múltiple (horas)");
        System.out.printf(Locale.ROOT,"n = %d, grados de libertad = %d%n",result.n(),result.degreesOfFreedom());
        System.out.printf(Locale.ROOT,"β0 = %.9f, β1 = %.9f, β2 = %.9f, β3 = %.9f%n",result.beta0(),result.beta1(),result.beta2(),result.beta3());
        System.out.printf(Locale.ROOT,"Horas proyectadas = %.9f%n",result.projectedHours());
        System.out.printf(Locale.ROOT,"σ residual = %.9f, t(0.35,%d) = %.9f, Range 70%% = %.9f%n",result.residualSigma(),result.degreesOfFreedom(),result.t035(),result.range70());
        System.out.printf(Locale.ROOT,"LPI 70%% = %.9f, UPI 70%% = %.9f%n",result.lowerPredictionInterval(),result.upperPredictionInterval());
    }
}
