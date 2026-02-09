package TALLER_1;

import java.util.Scanner;

public class Numero_cubo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int numero = sc.nextInt();

        int cubo = numero * numero * numero;

        System.out.println("El cubo de " + numero + " es: " + cubo);

        sc.close();
    }
}
