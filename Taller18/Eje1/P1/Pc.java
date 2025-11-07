package Taller18.Eje1.P1;

public class Pc implements Mantenimiento {
    @Override
    public void Repacion() {
        System.out.println("Reparando el Pc");
    }

    @Override
    public void Limpieza() {
        System.out.println("Limpiando el Pc");
    }   

}
