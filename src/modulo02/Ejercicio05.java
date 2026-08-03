package modulo02;

import java.util.Scanner;

public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el nombre del cliente: ");
        String cliente = teclado.nextLine();
        System.out.print("Ingrese el nombre del producto: ");
        String producto = teclado.nextLine();
        System.out.print("Ingrese la cantidad: ");
        int cantidad = teclado.nextInt();
        System.out.print("Ingrese el precio unitario: ");
        double precioUnitario = teclado.nextDouble();

        double subtotal = cantidad * precioUnitario;
        double iva = subtotal * 0.15;
        double total = subtotal + iva;

        System.out.println();
        System.out.println("Cliente: " + cliente);
        System.out.println("Producto: " + producto);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: " + precioUnitario);
        System.out.println();
        System.out.println("Subtotal: " + subtotal);
        System.out.println("IVA 15%: " + iva);
        System.out.println("Total: " + total);
        System.out.println();
        System.out.println("El cliente " + cliente + " debe pagar " + total + " dólares.");

        teclado.close();
    }
}
