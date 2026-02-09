package TALLER_2.Banco;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Cuenta> cuentas = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n===== MENU BANCO =====");
            System.out.println("1. Apertura de cuenta");
            System.out.println("2. Transferencias");
            System.out.println("3. Cajero automatico");
            System.out.println("4. Cierre de mes");
            System.out.println("5. Emitir cheque");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine(); // LIMPIAR BUFFER

            switch (opcion) {

                case 1:
                    System.out.println("\n--- Apertura de Cuenta ---");

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();

                    String representante = "";
                    if (edad < 18) {
                        System.out.print("Nombre del representante: ");
                        representante = sc.nextLine();
                    }

                    Cliente cliente = new Cliente(nombre, apellido, edad, representante);

                    System.out.println("Tipo de cuenta:");
                    System.out.println("1. Ahorros");
                    System.out.println("2. Corriente");
                    int tipo = sc.nextInt();

                    System.out.print("Saldo inicial: ");
                    double saldo = sc.nextDouble();

                    if (tipo == 1) {
                        cuentas.add(new CuentaAhorros(cliente, saldo));
                        System.out.println("Cuenta de ahorros creada.");
                    } else if (tipo == 2) {
                        if (saldo >= 200000) {
                            cuentas.add(new CuentaCorriente(cliente, saldo));
                            System.out.println("Cuenta corriente creada.");
                        } else {
                            System.out.println("Saldo minimo para cuenta corriente: 200000.");
                        }
                    }
                    break;

                case 2:
                    if (cuentas.size() < 2) {
                        System.out.println("Se requieren al menos dos cuentas.");
                        break;
                    }

                    System.out.print("Cuenta origen (0 a " + (cuentas.size() - 1) + "): ");
                    int origen = sc.nextInt();

                    System.out.print("Cuenta destino (0 a " + (cuentas.size() - 1) + "): ");
                    int destino = sc.nextInt();

                    System.out.print("Monto: ");
                    double monto = sc.nextDouble();

                    cuentas.get(origen).transferir(cuentas.get(destino), monto);
                    System.out.println("Transferencia realizada.");
                    break;

                case 3:
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas registradas.");
                        break;
                    }

                    System.out.print("Cuenta (0 a " + (cuentas.size() - 1) + "): ");
                    int idx = sc.nextInt();

                    System.out.print("Monto a retirar: ");
                    double retiro = sc.nextDouble();

                    System.out.println("Tipo de cajero:");
                    System.out.println("1. Cajero del banco");
                    System.out.println("2. Cajero externo");
                    int tipoCajero = sc.nextInt();

                    boolean cajeroPropio = (tipoCajero == 1);

                    if (cuentas.get(idx).retirar(retiro, cajeroPropio)) {
                        System.out.println(
                                cajeroPropio
                                ? "Retiro exitoso sin comision."
                                : "Retiro exitoso. Comision $4500 aplicada."
                        );
                    } else {
                        System.out.println("Fondos insuficientes.");
                    }
                    break;

                case 4:
    System.out.println("\n--- Cierre de Mes / Estado de Cuenta ---");

    if (cuentas.isEmpty()) {
        System.out.println("No hay cuentas registradas.");
        break;
    }

    for (int i = 0; i < cuentas.size(); i++) {
        Cuenta c = cuentas.get(i);

        System.out.println("\nCuenta #" + i);
        System.out.println("Cliente: "
                + c.getCliente().getNombres() + " "
                + c.getCliente().getApellidos());

        System.out.println("Tipo de cuenta: " + c.getTipoCuenta());

        double saldoAntes = c.getSaldo();
        c.cierreDeMes();
        double saldoDespues = c.getSaldo();

        System.out.println("Saldo anterior: " + saldoAntes);
        System.out.println("Saldo actual:   " + saldoDespues);

        if (c instanceof CuentaAhorros) {
            System.out.println("Aplicado: Interes mensual (2.2% anual)");
        } else if (c instanceof CuentaCorriente) {
            System.out.println("Aplicado: Mantenimiento mensual (1.5%)");
        }
    }
    break;


                case 5:
    System.out.println("\n--- Uso de Cheque ---");

    if (cuentas.isEmpty()) {
        System.out.println("No hay cuentas registradas.");
        break;
    }

    System.out.print("Cuenta (0 a " + (cuentas.size() - 1) + "): ");
    int idxCheque = sc.nextInt();

    Cuenta cuenta = cuentas.get(idxCheque);

    if (!(cuenta instanceof CuentaCorriente)) {
        System.out.println("El uso de cheques es solo para cuentas corrientes.");
        break;
    }

    System.out.print("Monto del cheque: ");
    double montoCheque = sc.nextDouble();

    CuentaCorriente cc = (CuentaCorriente) cuenta;

    if (cc.emitirCheque(montoCheque)) {
        System.out.println("Cheque emitido. Se cobro $3000.");
    } else {
        System.out.println("Fondos insuficientes.");
    }
    break;

    
    case 6:
    System.out.println("Saliendo del sistema...");
    break;


                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 6);

        sc.close();
    }
}
