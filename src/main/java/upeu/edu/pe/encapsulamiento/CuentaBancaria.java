package upeu.edu.pe.encapsulamiento;

import java.util.ArrayList;

public class CuentaBancaria {

    private String titular;
    private double saldo;
    private String numeroCuenta;
    private ArrayList<String> movimientos = new ArrayList<>();

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        }
    }

    // GETTERS
    public String getTitular() {
        return titular;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public ArrayList<String> getMovimientos() {
        return movimientos;
    }

    // MÉTODOS
    public boolean depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            movimientos.add("Depósito: +" + monto);
            return true;
        }
        return false;
    }

    public boolean retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            movimientos.add("Retiro: -" + monto);
            return true;
        }
        return false;
    }

    public boolean transferir(CuentaBancaria destino, double monto) {
        if (this.retirar(monto)) {
            destino.depositar(monto);
            movimientos.add("Transferencia enviada: -" + monto + " a " + destino.getNumeroCuenta());
            destino.movimientos.add("Transferencia recibida: +" + monto + " de " + this.numeroCuenta);
            return true;
        }
        return false;
    }
}