package Taller18.Eje2.P2;

public class Prueba {
    static public void main(String[] args) {

        pagosdefacturas c1 = new Banco();
        retiros c2 = new Banco();
        transferencias c3 = new Banco();
        c1.Pagar();
        c2.Retirar();
        c3.Transferir();
    } 

}
