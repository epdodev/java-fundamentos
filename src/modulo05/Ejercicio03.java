package modulo05;

import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el límite: ");
        int limite = teclado.nextInt();
        int contador = 1;

        while (contador <= limite) {
            System.out.println(contador);
            contador++;
        }

        teclado.close();
    }
}
