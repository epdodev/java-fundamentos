package modulo04;

import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el navegador que usa (Chrome, Firefox, Brave o Edge): ");
        String navegador = teclado.nextLine();

        switch (navegador) {
            case "Chrome":
                System.out.println("Navegador de Google");
                break;
            case "Firefox":
                System.out.println("Navegador de Firefox");
                break;
            case "Brave":
                System.out.println("Navegador de Brave");
                break;
            case "Edge":
                System.out.println("Navegador de Edge");
                break;
            default:
                System.out.println("Navegador no válido.");
        }

        teclado.close();
    }
}
