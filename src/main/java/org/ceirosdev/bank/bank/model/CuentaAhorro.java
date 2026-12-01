
package org.ceirosdev.bank.bank.model;

public class CuentaAhorro extends Cuenta implements Rentable {

  private double interesAnual;

  // Constructor
  public CuentaAhorro(Cliente titular, double saldoInicial) {
    super(titular, saldoInicial);

    this.interesAnual = 0.03;
  }

  // Comisión mensual
  @Override
  public double calcularComision() {
    return 2.0;
  }

  // Calcular intereses
  @Override
  public double calcularIntereses() {
    return saldo * interesAnual;
  }

  // Aplicar intereses al saldo
  @Override
  public void aplicarIntereses() {
    ingresar(calcularIntereses());
  }

  // Mostrar información
  @Override
  public void mostrarInformacion() {
    System.out.println(this);
  }

  @Override
  public String toString() {
    return getNumeroCuenta() + " - "
        + getTitular().getNombre()
        + " (" + String.format("%.2f €", getSaldo()) + ")";
  }
}
