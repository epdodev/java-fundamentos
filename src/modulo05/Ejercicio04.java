package modulo05;

import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de número a sumar: ");
        int limite = teclado.nextInt();
        int contador = 1;
        int suma = 0;

        while (contador <= limite) {
            suma = suma + contador;
            contador++;
        }

        System.out.println("La suma total es: " + suma);
        teclado.close();
    }
}
