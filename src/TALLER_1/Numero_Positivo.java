package TALLER_1;

import java.util.Scanner;

public class Numero_Positivo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = sc.nextInt();

        if (numero > 0) {
            System.out.println("El número es POSITIVO");
        } else if (numero == 0) {
            System.out.println("El número es CERO");
        } else {
            System.out.println("El número es NEGATIVO");
        }

        sc.close();
    }
}
