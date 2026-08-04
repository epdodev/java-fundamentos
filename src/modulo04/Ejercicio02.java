package modulo04;

import java.util.Scanner;

public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese un número (1-4): ");
        int numero = teclado.nextInt();

        switch (numero) {
            case 1:
                System.out.println("Crear usuario");
                break;
            case 2:
                System.out.println("Editar usuario");
                break;
            case 3:
                System.out.println("Eliminar usuario");
                break;
            case 4:
                System.out.println("Salir");
                break;
            default:
                System.out.println("Opción no válida");
        }

        teclado.close();
    }
}
