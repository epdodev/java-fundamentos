package modulo03;

import java.util.Scanner;

public class Ejercicio07 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("¿La cuenta está activa? ");
        boolean activa = teclado.nextBoolean();

        if (!activa) {
            System.out.println("La cuenta está inactiva.");
        } else {
            System.out.println("La cuenta está activa.");
        }

        teclado.close();
    }
}
