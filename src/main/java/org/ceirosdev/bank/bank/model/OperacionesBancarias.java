
package org.ceirosdev.bank.bank.model;

public interface OperacionesBancarias {

  void ingresar(double cantidad);

  boolean retirar(double cantidad);

  double consultarSaldo();
}
