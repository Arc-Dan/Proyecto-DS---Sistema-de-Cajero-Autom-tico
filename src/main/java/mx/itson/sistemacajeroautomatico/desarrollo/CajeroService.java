/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.sistemacajeroautomatico.desarrollo;

import mx.itson.sistemacajeroautomatico.modelo.CuentaModel;

/**
 *
 * @author dag13
 */
public class CajeroService {
    // Retiro
    public boolean retirar(CuentaModel cuenta, double monto) {
        if (monto <= 0) return false;
        if (cuenta.getSaldo() >= monto) {
            cuenta.setSaldo(cuenta.getSaldo() - monto);
            return true;
        }
        return false;
    }

    // Depósito
    public boolean depositar(CuentaModel cuenta, double monto) {
        if (monto <= 0) return false;
        cuenta.setSaldo(cuenta.getSaldo() + monto);
        return true;
    }

    /* Consulta de saldo
    public double consultarSaldo(Cuenta cuenta) {
        return cuenta.getSaldo();
    }
    */

    // Transferencia
    public boolean transferir(CuentaModel origen, CuentaModel destino, double monto) {
        if (monto <= 0) return false;
        if (origen.getSaldo() >= monto) {
            origen.setSaldo(origen.getSaldo() - monto);
            destino.setSaldo(destino.getSaldo() + monto);
            return true;
        }
        return false;
    }
}
