package TALLER_2.Banco;

public class CuentaCorriente extends Cuenta {

    public CuentaCorriente(Cliente cliente, double saldo) {
        super(cliente, saldo);
    }

    @Override
    public void depositar(double monto) {
        double comision;

        if (monto < 500000) {
            comision = 7000;
        } else if (monto < 2000000) {
            comision = 5000 + monto * 0.02;
        } else if (monto <= 10000000) {
            comision = 4000 + monto * 0.02;
        } else {
            comision = monto * 0.033;
        }

        saldo += monto - comision;
    }

    @Override
    public void cierreDeMes() {
        saldo -= saldo * 0.015;
    }
public boolean emitirCheque(double monto) {
    double total = monto + 3000;

    if (saldo >= total) {
        saldo -= total;
        return true;
    }
    return false;
}
}
