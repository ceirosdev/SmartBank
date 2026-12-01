
package org.ceirosdev.bank.bank.model;

public class CuentaCorriente extends Cuenta {

  private double limiteDescubierto;
  private double comisionMensual;

  // Constructor
  public CuentaCorriente(Cliente titular, double saldoInicial) {
    super(titular, saldoInicial);

    this.limiteDescubierto = 200.0;
    this.comisionMensual = 5.0;
  }

  // Sobrescribir retirada para permitir descubierto

  @Override
  public boolean retirar(double cantidad) {

    if (!Double.isFinite(cantidad) || cantidad <= 0) {
      return false;
    }

    double nuevoSaldo = saldo - cantidad;

    if (!Double.isFinite(nuevoSaldo)) {
      return false;
    }

    if (nuevoSaldo < -limiteDescubierto) {
      return false;
    }

    saldo = nuevoSaldo;
    return true;
  }


  // Comisión mensual
  @Override
  public double calcularComision() {
    return comisionMensual;
  }

  // Mostrar información
  @Override
  public void mostrarInformacion() {
    System.out.println(this);
  }

  // Getters
  public double getLimiteDescubierto() {
    return limiteDescubierto;
  }

  @Override
  public String toString() {
    return getNumeroCuenta() + " - "
        + getTitular().getNombre()
        + " (" + String.format("%.2f €", getSaldo()) + ")";
  }
}
