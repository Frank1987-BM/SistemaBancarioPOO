package TALLER_1;

import java.util.Scanner;

public class Calculo_IVA {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final double IVA = 0.19;

        System.out.print("Ingrese el valor de la compra: ");
        double compra = sc.nextDouble();

        double valorIVA = compra * IVA;
        double total = compra + valorIVA;

        System.out.println("\nDETALLE DE LA FACTURA");
        System.out.println("Compra sin IVA: $" + compra);
        System.out.println("IVA (19%): $" + valorIVA);
        System.out.println("Total con IVA: $" + total);

        sc.close();
    }
}
