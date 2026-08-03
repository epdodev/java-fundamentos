package modulo02;

import java.util.Scanner;

public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        String nombre = teclado.nextLine();
        System.out.print("Ingrese su edad: ");
        int edad = teclado.nextInt();
        System.out.println();

        System.out.println("Hola " + nombre);
        System.out.println("Tienes " + edad + " años");

        teclado.close();
    }
}