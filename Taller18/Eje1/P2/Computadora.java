package Taller18.Eje1.P2;

interface  Reparaciones {
void reparacion();  

}
interface Limpiezas {
void limpieza();
}
public class Computadora implements Reparaciones, Limpiezas {
    @Override
    public void reparacion() {
        System.out.println("Reparando la Computadora");
    }

    @Override
    public void limpieza() {
        System.out.println("Limpiando la Computadora");
    }   
}

