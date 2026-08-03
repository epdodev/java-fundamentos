package modulo01;

public class Ejercicio04 {
    public static void main(String[] args) {
        String empleado = "Lionel Messi";
        int horasTrabajadas = 40;
        double pagoPorHora = 15.50;

        double salarioSemanal = horasTrabajadas * pagoPorHora;

        System.out.println("Empleado: " + empleado);
        System.out.println("Horas trabajadas: " + horasTrabajadas);
        System.out.println("Pago por hora: " + pagoPorHora);
        System.out.println("Salario semanal: " + salarioSemanal);
        System.out.println("El empleado " + empleado + " ganará " + salarioSemanal + " dólares esta semana.");
    }
}
