package TALLER_1;

import java.util.Scanner;

public class Suma_Positiva {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int n1 = sc.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int n2 = sc.nextInt();

        int suma = n1 + n2;

        System.out.println("La suma es: " + suma);

        if (suma > 0) {
            System.out.println("La suma es POSITIVA");
        } else if (suma == 0) {
            System.out.println("La suma es CERO");
        } else {
            System.out.println("La suma es NEGATIVA");
        }

        sc.close();
    }
}
