package es.etg.ende.pruebas;

public class Maquina {

    public static final int MAYORIA_EDAD = 18;
    public static final int EDAD_MAXIMA = 150;
    public static final int EDAD_MINIMA = 0;

    /**
     * Este método simula la solicitud de una bebida a una máquina de bebidas
     * @param bebida que desea el usuario
     * @param edad edad del usuario
     * @return si el usuario tiene una edad válida (entre 0 y 150): Si solicita agua le ofrece agua
     * si solicita cerveza y tiene 18 o más años le ofrece cerveza. En cualquier otro caso devuelve null
     */
    public static Bebida pedir(Bebida bebida, int edad){
        Bebida consumicion = null;

        if(edad >= EDAD_MINIMA && edad <= EDAD_MAXIMA){
            if(bebida == Bebida.AGUA){
                consumicion = Bebida.AGUA;
            }else if(edad >= MAYORIA_EDAD){
                consumicion = Bebida.CERVEZA;
            }
        }

        return consumicion;
    }
}