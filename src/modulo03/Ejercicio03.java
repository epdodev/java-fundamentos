package modulo03;

import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String estudiante = teclado.nextLine();
        System.out.print("Ingrese el promedio: ");
        double promedio = teclado.nextDouble();

        System.out.println();
        System.out.println("Estudiante: " + estudiante);
        System.out.println("Promedio: " + promedio);
        System.out.println();

        if (promedio >= 90) {
            System.out.println("Excelente.");
        } else if (promedio >= 70) {
            System.out.println("Aprobado.");
        } else {
            System.out.println("Reprobado.");
        }

        System.out.println();
        System.out.println("El estudiante " + estudiante + " tiene un promedio de " + promedio + ".");

        teclado.close();
    }
}
