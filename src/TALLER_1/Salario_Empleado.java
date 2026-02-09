package TALLER_1;

import java.util.Scanner;

public class Salario_Empleado {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese las horas trabajadas: ");
        double horas = sc.nextDouble();

        System.out.print("Ingrese el valor por hora ($): ");
        double valorHora = sc.nextDouble();

        double sueldo = horas * valorHora;

        System.out.println("\nDETALLE DEL PAGO");
        System.out.println("Horas trabajadas: " + horas);
        System.out.println("Valor por hora: $" + valorHora);
        System.out.println("Sueldo a pagar: $" + sueldo);

        sc.close();
    }
}
