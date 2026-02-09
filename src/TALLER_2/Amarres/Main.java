package TALLER_2.Amarres;

import TALLER_2.Amarres.Cliente2;
import TALLER_2.Amarres.Barco2;
import TALLER_2.Amarres.Alquiler2;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA DE ALQUILER DE AMARRES ===");

        // Cliente
        System.out.print("Nombre cliente: ");
        String nombre = sc.nextLine();

        System.out.print("Documento: ");
        String doc = sc.nextLine();

        System.out.print("Telefono: ");
        String tel = sc.nextLine();

        Cliente2 cliente = new Cliente2(nombre, doc, tel);

        // Barco
        System.out.print("Matricula barco: ");
        String mat = sc.nextLine();

        System.out.print("Eslora: ");
        double eslora = sc.nextDouble();

        System.out.print("Año fabricacion: ");
        int anio = sc.nextInt();

        Barco2 barco = new Barco2(mat, eslora, anio);

        // Alquiler
        System.out.print("Dias de alquiler: ");
        int dias = sc.nextInt();

        Alquiler2 alquiler = new Alquiler2(cliente, barco, dias);

        alquiler.imprimirRecibo();

        sc.close();
    }
}
