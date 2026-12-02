package com.psp.program7;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Command-line entry point. Input: estimate on line 1, then one x|y pair per line. */
public class Main {
    public static void main(String[] args) throws IOException {
        if(args.length!=1) throw new IllegalArgumentException("Uso: Main <archivo.txt>");
        List<String> lines=Files.readAllLines(Path.of(args[0]),StandardCharsets.UTF_8).stream()
                .map(String::trim).filter(s->!s.isEmpty()&&!s.startsWith("#")).toList();
        if(lines.isEmpty()) throw new IllegalArgumentException("El archivo no contiene datos.");
        double estimate=Double.parseDouble(lines.get(0));
        List<Double> xs=new ArrayList<>(), ys=new ArrayList<>();
        for(String line:lines.subList(1,lines.size())) {
            String[] pair=line.split("\\|",-1);
            if(pair.length!=2) throw new IllegalArgumentException("Cada par debe tener formato x|y: "+line);
            xs.add(Double.parseDouble(pair[0].trim())); ys.add(Double.parseDouble(pair[1].trim()));
        }
        double[] x=xs.stream().mapToDouble(Double::doubleValue).toArray();
        double[] y=ys.stream().mapToDouble(Double::doubleValue).toArray();
        ProbeCalculator.Analysis a=new ProbeCalculator().analyze(x,y,estimate);
        System.out.printf(Locale.ROOT,"Resultado PROBE: %s%n",Path.of(args[0]).getFileName());
        System.out.printf(Locale.ROOT,"r = %.9f, r² = %.9f, t = %.9f, área de cola = %.9g%n",a.correlation(),a.coefficientOfDetermination(),a.tStatistic(),a.significanceTailArea());
        System.out.printf(Locale.ROOT,"β0 = %.9f, β1 = %.9f, yk = %.9f%n",a.intercept(),a.slope(),a.prediction());
        System.out.printf(Locale.ROOT,"σ = %.9f, Range 70%% = %.9f, LPI = %.9f, UPI = %.9f%n",a.residualStandardDeviation(),a.predictionRange(),a.lowerPredictionInterval(),a.upperPredictionInterval());
    }
}
