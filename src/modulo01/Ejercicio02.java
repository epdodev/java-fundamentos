package modulo01;

public class Ejercicio02 {
    public static void main(String[] args) {

        String titular;
        double saldo;
        double deposito = 250.00;
        double retiro = 300.00;

        titular = "Jude Bellingham";
        saldo = 1000.00;
        System.out.println("Titular: " + titular);
        System.out.println("Saldo inicial: " + saldo);

        saldo = saldo + deposito;
        System.out.println("Saldo nuevo: " + saldo);

        saldo = saldo - retiro;
        System.out.println("Saldo final: " + saldo);

    }
}
