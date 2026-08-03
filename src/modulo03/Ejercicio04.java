package modulo03;

import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Nombre del empleado: ");
        String empleado = teclado.nextLine();
        System.out.print("Años trabajando en la empresa: ");
        int anhosTrabajando = teclado.nextInt();

        System.out.println();
        System.out.println("Empleado: " + empleado);
        System.out.println("Antiguedad: " + anhosTrabajando);
        System.out.println();

        if (anhosTrabajando >= 10) {
            System.out.println("Empleado con larga trayectoria.");
        } else if (anhosTrabajando >= 5) {
            System.out.println("Empleado experimentado.");
        } else {
            System.out.println("Empleado nuevo.");
        }

        System.out.println();
        System.out
                .println("El empleado " + empleado + " tiene un total de " + anhosTrabajando + " años en la empresa.");

        teclado.close();

    }
}