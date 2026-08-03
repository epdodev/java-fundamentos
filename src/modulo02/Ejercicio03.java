package modulo02;

import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        String nombre = teclado.nextLine();
        System.out.print("Ingrese la nota 1: ");
        double nota1 = teclado.nextDouble();
        System.out.print("Ingrese su nota 2: ");
        double nota2 = teclado.nextDouble();
        System.out.print("Ingrese su nota 3: ");
        double nota3 = teclado.nextDouble();
        System.out.println();

        double promedio = (nota1 + nota2 + nota3) / 3;

        System.out.println("Estudiante: " + nombre);
        System.out.println();

        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Nota 3: " + nota3);
        System.out.println();

        System.out.println("Promedio: " + promedio);

        teclado.close();
    }
}
