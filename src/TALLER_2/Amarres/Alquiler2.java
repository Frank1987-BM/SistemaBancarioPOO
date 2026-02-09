package TALLER_2.Amarres;

public class Alquiler2 {

    private Cliente2 cliente;
    private Barco2 barco;
    private int dias;

    private static final double PRECIO_DIA = 25000;
    private static final double IMPUESTO = 0.19;

    public Alquiler2(Cliente2 cliente, Barco2 barco, int dias) {
        this.cliente = cliente;
        this.barco = barco;
        this.dias = dias;
    }

    public double calcularTotal() {
        double base = dias * PRECIO_DIA;
        return base + (base * IMPUESTO);
    }

    public void imprimirRecibo() {
        System.out.println("\n===== RECIBO DE ALQUILER =====");

        cliente.imprimirDatos();
        System.out.println();

        barco.imprimirDatos();
        System.out.println();

        System.out.println("Días: " + dias);
        System.out.printf("TOTAL A PAGAR: $%.2f\n", calcularTotal());
    }
}
