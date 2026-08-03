package modulo02;

import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el nombre del empleado: ");
        String empleado = teclado.nextLine();
        System.out.print("Ingrese las horas trabajadas: ");
        int horasTrabajadas = teclado.nextInt();
        System.out.print("Ingrese el pago por horas: ");
        double pagoPorHora = teclado.nextDouble();

        double salarioSemanal = horasTrabajadas * pagoPorHora;

        System.out.println("Empleado: " + empleado);
        System.out.println();
        System.out.println("Horas trabajadas: " + horasTrabajadas);
        System.out.println("Pago por hora: " + pagoPorHora);
        System.out.println();
        System.out.println("Salario semanal: " + salarioSemanal);
        System.out.println();
        System.out.println("El empleado " + empleado + " ganará " + salarioSemanal + " doláres esta semana.");

        teclado.close();
    }
}