package modulo03;

import java.util.Scanner;

public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Nombre del estudiante: ");
        String estudiante = teclado.nextLine();
        System.out.print("Promedio: ");
        double promedio = teclado.nextDouble();
        System.out.print("Porcentaje de asistencia: ");
        int asistencia = teclado.nextInt();

        System.out.println();
        System.out.println("Nombre: " + estudiante);
        System.out.println("Promedio: " + promedio);
        System.out.println("Asistencia: " + asistencia);
        System.out.println();

        if (promedio >= 70 && asistencia >= 80) {
            System.out.println("El estudiante aprobó el curso.");
        } else {
            System.out.println("El estudiante no aprobó el curso.");
        }

        teclado.close();
    }
}
