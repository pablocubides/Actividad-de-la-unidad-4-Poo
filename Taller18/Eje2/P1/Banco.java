package Taller18.Eje2.P1;

public class Banco implements OperacionBancaria {
    @Override
    public Void transferencias() {
        System.out.println("Realizar transferencia");
        return null;
    }

    @Override
    public void retiros() {
        System.out.println("Realizar retiro");
    }

    @Override
    public void pagosdefacturas() {
        System.out.println("Realizar pago de factura");
    }

}
