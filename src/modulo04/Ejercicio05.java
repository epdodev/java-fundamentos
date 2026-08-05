package modulo04;

import java.util.Scanner;

public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la calificación (A, B, C, D y F): ");
        String calificacion = teclado.nextLine();

        switch (calificacion) {
            case "A":
                System.out.println("Excelente");
                break;
            case "B":
                System.out.println("Muy bien");
                break;
            case "C":
                System.out.println("Bien");
                break;
            case "D":
                System.out.println("Debe mejorar");
                break;
            case "F":
                System.out.println("Reprobado");
                break;
            default:
                System.out.println("Calificación no válida.");
        }

        System.out.println("Hola, Mundo");

        teclado.close();
    }
}
