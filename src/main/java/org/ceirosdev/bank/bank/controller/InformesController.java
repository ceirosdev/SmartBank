
package org.ceirosdev.bank.bank.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import org.ceirosdev.bank.bank.model.Banco;
import org.ceirosdev.bank.bank.model.Cliente;
import org.ceirosdev.bank.bank.model.Cuenta;

public class InformesController {

  @FXML
  private Label clientesLabel;

  @FXML
  private Label cuentasLabel;

  @FXML
  private Label contadorLabel;

  @FXML
  private Label mensajeLabel;

  private Banco banco;

  public void setBanco(Banco banco) {
    this.banco = banco;
    actualizarResumen();
  }

  private void actualizarResumen() {
    int totalClientes = banco.getClientes().size();
    int totalCuentas = 0;

    for (Cliente cliente : banco.getClientes()) {
      totalCuentas += cliente.getCuentas().size();
    }

    clientesLabel.setText("Clientes registrados: " + totalClientes);
    cuentasLabel.setText("Cuentas registradas: " + totalCuentas);

    contadorLabel.setText(
        "Contador histórico de cuentas: "
            + Cuenta.getContadorCuentas()
    );
  }

  @FXML
  private void aplicarComisiones() {
    banco.aplicarComisionesMensuales();

    actualizarResumen();

    mensajeLabel.setText(
        "Se ha ejecutado el proceso de aplicación de comisiones mensuales."
    );
  }

  @FXML
  private void aplicarIntereses() {
    banco.aplicarInteresesAnuales();

    actualizarResumen();

    mensajeLabel.setText(
        "Se ha ejecutado el proceso de aplicación de intereses anuales."
    );
  }
}
