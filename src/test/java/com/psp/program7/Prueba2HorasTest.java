package com.psp.program7;

import org.junit.jupiter.api.Test;

class Prueba2HorasTest {
    @Test void proxyContraHorasRealesDeTabla1() throws Exception {
        FixtureReader.assertMatches(FixtureReader.read("prueba-2-horas.txt"),new double[]{
                .933306898,.871061766,7.98203e-5,-4.038881575,.16812665,60.85800528,
                27.55764748,88.41565276,33.3003578});
    }
}
