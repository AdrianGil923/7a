package com.psp.program7;

import org.junit.jupiter.api.Test;

class Prueba4HorasTest {
    @Test void horasProgramas3a6ConProxyPrograma7Demo() throws Exception {
        FixtureReader.assertMatches(FixtureReader.read("prueba-4-horas-demo.txt"),new double[]{
                .969111052,.939176231,.030888948,-14.877680556,.269087956,10.685675278,
                12.801559357,23.487234635,-2.115884080});
    }
}
