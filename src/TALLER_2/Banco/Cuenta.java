package TALLER_2.Banco;

public abstract class Cuenta {

    protected Cliente cliente;
    protected double saldo;

    public Cuenta(Cliente cliente, double saldo) {
        this.cliente = cliente;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        saldo += monto;
    }

    // Metodo original (transferencias)
    public boolean retirar(double monto) {
        if (saldo >= monto) {
            saldo -= monto;
            return true;
        }
        return false;
    }

    // Metodo NUEVO para cajero automatico
    public boolean retirar(double monto, boolean cajeroPropio) {
        double comision = cajeroPropio ? 0 : 4500;
        double total = monto + comision;

        if (saldo >= total) {
            saldo -= total;
            return true;
        }
        return false;
    }

    public void transferir(Cuenta destino, double monto) {
        if (retirar(monto)) {
            destino.depositar(monto);
        }
    }

    public abstract void cierreDeMes();
public Cliente getCliente() {
    return cliente;
}

public String getTipoCuenta() {
    return this.getClass().getSimpleName();
}
}
