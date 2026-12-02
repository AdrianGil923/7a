package com.psp.program7;

import org.junit.jupiter.api.Test;

class Prueba3TamanoTest {
    @Test void tamanoProgramas3a6ConProxyPrograma7Demo() throws Exception {
        FixtureReader.assertMatches(FixtureReader.read("prueba-3-tamano-demo.txt"),new double[]{
                .718836575,.516726022,.281163425,139.919321931,.686778663,205.163294930,
                124.162037710,329.325332639,81.001257220});
    }
}
