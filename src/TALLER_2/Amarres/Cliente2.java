package TALLER_2.Amarres;

public class Cliente2 {

    private String nombre;
    private String documento;
    private String telefono;

    public Cliente2(String nombre, String documento, String telefono) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
    }

    public void imprimirDatos() {
        System.out.println("CLIENTE");
        System.out.println("Nombre: " + nombre);
        System.out.println("Documento: " + documento);
        System.out.println("Teléfono: " + telefono);
    }
}
