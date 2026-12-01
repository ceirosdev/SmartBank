
package org.ceirosdev.bank.bank.model;

public abstract class Cuenta implements OperacionesBancarias {

  private String numeroCuenta;
  protected double saldo;
  private Cliente titular;

  private static int contadorCuentas = 0;

  // Constructor
  public Cuenta(Cliente titular, double saldoInicial) {

    if (titular == null) {
      throw new IllegalArgumentException("El titular no puede ser nulo.");
    }

    if (!Double.isFinite(saldoInicial) || saldoInicial < 0) {
      throw new IllegalArgumentException("El saldo inicial debe ser válido y no negativo.");
    }

    this.titular = titular;
    this.saldo = saldoInicial;

    contadorCuentas++;
    this.numeroCuenta = String.format("SB%04d", contadorCuentas);
  }

  // Ingresar dinero

  @Override
  public void ingresar(double cantidad) {

    if (!Double.isFinite(cantidad) || cantidad <= 0) {
      throw new IllegalArgumentException(
          "La cantidad debe ser positiva y finita."
      );
    }

    double nuevoSaldo = saldo + cantidad;

    if (!Double.isFinite(nuevoSaldo)) {
      throw new IllegalArgumentException(
          "La operación produciría un saldo inválido."
      );
    }

    saldo = nuevoSaldo;
  }


  // Sobrecarga de ingresar
  public void ingresar(double cantidad, String concepto) {

    ingresar(cantidad);
    System.out.println("Ingreso realizado: " + concepto);
  }

  // Retirar dinero



  @Override
  public boolean retirar(double cantidad) {

    if (!Double.isFinite(cantidad) || cantidad <= 0) {
      return false;
    }

    if (cantidad > saldo) {
      return false;
    }

    double nuevoSaldo = saldo - cantidad;

    if (!Double.isFinite(nuevoSaldo)) {
      return false;
    }

    saldo = nuevoSaldo;
    return true;
  }




  // Consultar saldo
  @Override
  public double consultarSaldo() {
    return saldo;
  }

  // Método abstracto: cada cuenta calcula su comisión
  public abstract double calcularComision();

  // Mostrar información
  public void mostrarInformacion() {
    System.out.println(this);
  }

  // Getters
  public String getNumeroCuenta() {
    return numeroCuenta;
  }

  public Cliente getTitular() {
    return titular;
  }

  public double getSaldo() {
    return saldo;
  }

  public static int getContadorCuentas() {
    return contadorCuentas;
  }

  @Override
  public String toString() {
    return numeroCuenta + " - " + titular.getNombre()
        + " (" + String.format("%.2f €", saldo) + ")";
  }
}
