package Taller18.Eje3.P2;

interface Conducir {
    void conducir();
}

interface CargarMercancia {
    void cargarMercancia();
}

public class coche implements Conducir, CargarMercancia {

    @Override
    public void conducir() {
        System.out.println("Conduciendo el coche");
    }

    @Override
    public void cargarMercancia() {
        System.out.println("Cargando la mercancía en el coche");
    }

    public static void main(String[] args) {
        coche c = new coche();
        c.cargarMercancia();
        c.conducir();
    }
}