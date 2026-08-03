package modulo03;

import java.util.Scanner;

public class Ejercicio06 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Nombre de la persona: ");
        String persona = teclado.nextLine();
        System.out.print("Edad: ");
        int edad = teclado.nextInt();

        System.out.println();
        System.out.println("Nombre: " + persona);
        System.out.println("Edad: " + edad);
        System.out.println();

        if (edad < 12 || edad >= 60) {
            System.out.println("Tiene tarifa preferencial.");
        } else {
            System.out.println("Paga tarifa normal.");
        }

        teclado.close();
    }
}
