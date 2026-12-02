package com.psp.program7;

import org.junit.jupiter.api.Test;

class Prueba1TamanoTest {
    @Test void proxyContraTamanoRealDeTabla1() throws Exception {
        FixtureReader.assertMatches(FixtureReader.read("prueba-1-tamano.txt"),new double[]{
                .954496574,.91106371,1.77517e-5,-22.55253275,1.727932426,644.4293838,
                230.0017197,874.4311035,414.427664});
    }
}
