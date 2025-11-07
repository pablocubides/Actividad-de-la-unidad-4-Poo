package Taller18.Eje3.P1;

interface Vehiculo {
void conducir();
void cargarmencacia();
}
public class coche implements Vehiculo {
    @Override
    public void conducir() {
        System.out.println("Conduciendo el carro");
    }

    @Override
    public void cargarmencacia() {
        System.out.println("Cargando el carro");
    }
    static public void main(String[] args) {
    Vehiculo c = new coche();

    c.cargarmencacia();
    c.conducir();
}
    }
    
