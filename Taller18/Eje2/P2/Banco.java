package Taller18.Eje2.P2;

public class Banco implements pagosdefacturas, retiros, transferencias {   
    
    @Override
    public void Transferir() {
        System.out.println("Realizar transferencia");
        
    }

    @Override
    public void Retirar() {
        System.out.println("Realizar retiro");
    }

    @Override
    public void Pagar() {
        System.out.println("Realizar pago de factura");
    }

}
