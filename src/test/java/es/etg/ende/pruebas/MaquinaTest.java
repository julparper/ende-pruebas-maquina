package es.etg.ende.pruebas;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MaquinaTest {
    
    public static final Bebida ERROR = null;

    @Test
    public void pedirTest(){

        assertAll(
            () -> assertEquals(Bebida.AGUA, Maquina.pedir(Bebida.AGUA, 0)),
            () -> assertEquals(ERROR, Maquina.pedir(Bebida.CERVEZA, 0)),
            () -> assertEquals(Bebida.AGUA, Maquina.pedir(Bebida.AGUA, 7)),
            () -> assertEquals(ERROR, Maquina.pedir(Bebida.CERVEZA, 7)),
            () -> assertEquals(Bebida.AGUA, Maquina.pedir(Bebida.AGUA, 18)),
            () -> assertEquals(Bebida.CERVEZA, Maquina.pedir(Bebida.CERVEZA, 18))

            //[...] Faltaría añadir el resto de las pruebas
        );
    }
}
