package TALLER_2.Banco;

public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(Cliente cliente, double saldo) {
        super(cliente, saldo);
    }

    @Override
    public void cierreDeMes() {
        double interesMensual = saldo * 0.022 / 12;
        saldo += interesMensual;
    }
}
