package TALLER_1;

import java.util.Scanner;

public class Operaciones_Basicas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        double n1 = sc.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        double n2 = sc.nextDouble();

        System.out.println("\nOPERACIONES:");

        System.out.println(n1 + " + " + n2 + " = " + (n1 + n2));
        System.out.println(n1 + " - " + n2 + " = " + (n1 - n2));
        System.out.println(n1 + " * " + n2 + " = " + (n1 * n2));

        if (n2 != 0) {
            System.out.println(n1 + " / " + n2 + " = " + (n1 / n2));
        } else {
            System.out.println(n1 + " / " + n2 + " = No se puede dividir por cero");
        }

        sc.close();
    }
}
