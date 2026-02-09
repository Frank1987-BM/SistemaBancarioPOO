package TALLER_2.Amarres;

public class Barco2 {

    private String matricula;
    private double eslora;
    private int anio;

    public Barco2(String matricula, double eslora, int anio) {
        this.matricula = matricula;
        this.eslora = eslora;
        this.anio = anio;
    }

    public void imprimirDatos() {
        System.out.println("BARCO");
        System.out.println("Matrícula: " + matricula);
        System.out.println("Eslora: " + eslora + " metros");
        System.out.println("Año: " + anio);
    }
}
