
package org.ceirosdev.bank.bank.model;

public class CuentaJoven extends Cuenta implements Rentable {

  private double bonificacion;

  // Constructor
  public CuentaJoven(Cliente titular, double saldoInicial) {
    super(validarTitular(titular), saldoInicial);

    this.bonificacion = 0.01;
  }

  // Validar edad antes de crear la cuenta
  private static Cliente validarTitular(Cliente titular) {

    if (titular == null) {
      throw new IllegalArgumentException("El titular no puede ser nulo.");
    }

    if (titular.getEdad() < 18 || titular.getEdad() > 25) {
      throw new IllegalArgumentException(
          "La cuenta joven requiere una edad entre 18 y 25 años."
      );
    }

    return titular;
  }

  // Comisión mensual
  @Override
  public double calcularComision() {
    return 0.0;
  }

  // Calcular bonificación anual
  @Override
  public double calcularIntereses() {
    return saldo * bonificacion;
  }

  // Aplicar bonificación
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
