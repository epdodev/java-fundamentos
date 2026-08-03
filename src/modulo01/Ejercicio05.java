package modulo01;

public class Ejercicio05 {
    public static void main(String[] args) {
        String cliente = "Ronaldinho Gaucho";
        String producto = "Teclado mecánico";
        int cantidad = 2;
        double precioUnitario = 45.99;
        double subtotal = cantidad * precioUnitario;
        double iva = subtotal * 0.15;
        double total = subtotal + iva;

        System.out.println("Cliente: " + cliente);
        System.out.println();
        System.out.println("Producto: " + producto);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: " + precioUnitario);
        System.out.println();
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Iva 15%: " + iva);
        System.out.println("Total: " + total);
        System.out.println();
        System.out.println("El cliente " + cliente + " debe pagar " + total + " dólares.");
    }
}