package es.etg.ende.pruebas;

public class Maquina {

    public static final int MAYORIA_EDAD = 18;

    public static Bebida pedir(Bebida bebida, int edad){
        Bebida consumicion = null;

        if(bebida == Bebida.AGUA){
            consumicion = Bebida.AGUA;
        }else if(edad > MAYORIA_EDAD){
            consumicion = Bebida.CERVEZA;
        }

        return consumicion;
    }
}