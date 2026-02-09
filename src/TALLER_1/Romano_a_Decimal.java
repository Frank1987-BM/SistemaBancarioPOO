package TALLER_1;

import java.util.Scanner;

public class Romano_a_Decimal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese número romano: ");
        String romano = sc.nextLine().toUpperCase();

        int resultado = convertirRomano(romano);

        System.out.println("Equivalente decimal: " + resultado);

        sc.close();
    }

    // Método que convierte romano a decimal
    public static int convertirRomano(String r) {

        int total = 0;

        for (int i = 0; i < r.length(); i++) {

            int actual = valor(r.charAt(i));

            if (i < r.length() - 1 && actual < valor(r.charAt(i + 1))) {
                total -= actual;
            } else {
                total += actual;
            }
        }

        return total;
    }

    // Método que devuelve el valor de cada símbolo
    public static int valor(char c) {

        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }
}
