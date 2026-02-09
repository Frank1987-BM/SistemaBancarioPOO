package TALLER_1;

import java.util.Scanner;

public class Numero_1al9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número entre 1 y 9: ");
        int numero = sc.nextInt();

        if (numero >= 1 && numero <= 9) {

            System.out.println("\nTabla del " + numero);

            for (int i = 1; i <= 10; i++) {
                System.out.println(numero + " x " + i + " = " + (numero * i));
            }

        } else {
            System.out.println("Error: el número debe estar entre 1 y 9");
        }

        sc.close();
    }
}
