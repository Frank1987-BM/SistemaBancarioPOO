package TALLER_2.Matricula;



import java.util.Scanner;

public class Problema_1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SISTEMA DE MATRICULA =====");

        // MENÚ CARRERAS
        System.out.println("Seleccione la carrera:");
        System.out.println("1. Ingenieria de Sistemas");
        System.out.println("2. Administracion de Empresas");
        System.out.println("3. Contaduria Publica");
        System.out.print("Opcion: ");
        int carrera = sc.nextInt();
        sc.nextLine();

        // DATOS ESTUDIANTE
        System.out.print("Nombres: ");
        String nombres = sc.nextLine();

        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();

        System.out.print("Documento: ");
        String documento = sc.nextLine();

        System.out.print("Direccion: ");
        String direccion = sc.nextLine();

        System.out.print("Telefono: ");
        String telefono = sc.nextLine();

        System.out.print("Semestre: ");
        int semestre = sc.nextInt();

        System.out.print("¿Curso en linea (sin aplazadas)? (true/false): ");
        boolean enLinea = sc.nextBoolean();

        double total = 0;
        double precioCredito = 0;

        // DEFINIR PRECIO POR CRÉDITO
        if (semestre <= 3) {
            precioCredito = 20;
        } else if (semestre <= 6) {
            precioCredito = 25;
        } else {
            precioCredito = 30;
        }

        // CÁLCULOS
        if (enLinea) {

            total = 1500;

            if (semestre >= 5) {
                total += total * 0.05;
            }

        } else {

            System.out.print("Creditos del semestre: ");
            int creditos = sc.nextInt();

            System.out.print("Creditos perdidos: ");
            int perdidos = sc.nextInt();

            total = (creditos * precioCredito) + (perdidos * precioCredito);
        }

        // MOSTRAR RECIBO
        System.out.println("\n===== RECIBO DE INSCRIPCIÓN =====");
        System.out.println("Estudiante: " + nombres + " " + apellidos);
        System.out.println("Documento: " + documento);
        System.out.println("Direccion: " + direccion);
        System.out.println("Telefono: " + telefono);
        System.out.println("Semestre: " + semestre);
        System.out.println("Precio por credito: $" + precioCredito);
        System.out.printf("TOTAL A PAGAR: $%.2f%n", total);

        sc.close();
    }
}
