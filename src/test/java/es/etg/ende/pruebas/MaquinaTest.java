package es.etg.ende.pruebas;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MaquinaTest {
    

    @Test
    public void pedirTest(){

        assertAll(
            () -> assertEquals(Bebida.AGUA, Maquina.pedir(Bebida.AGUA, 0)),
            () -> assertEquals(null, Maquina.pedir(Bebida.CERVEZA, 0))

            //[...] Faltaría añadir el resto de las pruebas
        );
    }
}
